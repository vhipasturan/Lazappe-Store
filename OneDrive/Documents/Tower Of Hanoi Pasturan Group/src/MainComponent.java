/**
 * The main component, where the objects are drawn.
 * @author ang
 * @version 1.0
 */

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.Stack;
import javax.swing.JComponent;

public class MainComponent extends JComponent {
    //Constants
    public static final Color[] COLOR_ARRAY = {
        new Color(34, 139, 34), // forest green
        new Color(50,205,50), // lime green
        new Color(255,215,0), // gold
        new Color(255,165,0), // orange
        new Color(255,69,0), // orangered
        new Color(220,20,60), // crimson
        new Color(199,21,133), // mediumvioletred
        new Color(138,43,226), // blueviolet
        Color.BLUE,
        Color.CYAN,
        new Color(0,191,255), // deep sky blue
        new Color(255,105,180) // hot pink
    };
    public static final int X_START = 50;
    public static final int X_END = 500;
    public static final int Y_END = 300;
    public static final int ROD_LENGTH = 200;
    public static final int ROD_GAP = 150;
    public static final int SIDE_GAP = 75;
    public static final int THICKNESS = 3;
    public static final int STRING_ADJUST = 30;
    
    //Instance Variabless
    private Rods rods;
    // HUD/state
    private int movesMade = 0;
    private long elapsedMillis = 0;
    private int pieces = 4;
    private int speedMs = Disk.ANIMATION_DURATION;
    private int minimumMoves = 7; // 2^4 - 1 for 4 disks
    // Mouse dragging state
    private Disk draggedDisk = null;
    private int draggedFromRod = -1;
    private int dragMouseX = 0;
    private int dragMouseY = 0;
    // Invalid move feedback
    private String lastMoveMessage = "";
    private long lastMoveMessageTime = 0;
    private static final long MESSAGE_DURATION = 2000; // Show message for 2 seconds
    
    /**
     * The constructor, it takes a Rods object as an input.
     * @param rods A Rods object containing the necessary data for the GUI. 
     */
    public MainComponent(Rods rods) {
        this.rods = rods;
        addMouseListener(new DiskMouseListener());
        addMouseMotionListener(new DiskMouseMotionListener());
    }

    public void setMovesMade(int moves) {
        this.movesMade = moves;
    }

    public int getMovesMade() {
        return this.movesMade;
    }

    public void setElapsedMillis(long ms) {
        this.elapsedMillis = ms;
    }

    public void setPieces(int p) {
        this.pieces = p;
    }

    public void setSpeedMs(int s) {
        this.speedMs = s;
    }

    public void setMinimumMoves(int min) {
        this.minimumMoves = min;
    }
    
    /**
     * Updates the graphics.
     */
    public void update() {
        removeAll();
        revalidate();
        repaint();
    }
    
    /**
     * Updates the graphics according to the new Rods object given as an input.
     * @param newRods The new Rods object given as an input.
     */
    public void updateRods(Rods newRods) {
        rods = newRods;
        removeAll();
        revalidate();
        repaint();
    }

    /**
     * The method that paints the component using a Graphics object.
     * @param g The graphics object.
     */
    public void paintComponent(Graphics g) {
        // Enable smooth rendering and paint background
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        // background color (similar to reference)
        g2.setColor(new Color(82, 140, 170));
        g2.fillRect(0, 0, getWidth(), getHeight());
        paintRods(g2);
        
        Rod[] rodArray =  rods.getRodArray();
        for (int i = 0; i < rodArray.length; i++) {
            Stack<Disk> disksOnTop  = rodArray[i].getDisksOnTop();
            for (int j = 0; j < disksOnTop.size(); j++) {
                Disk disk = disksOnTop.get(j);
                // Skip painting if disk is currently animating
                if (!disk.isAnimating()) {
                    paintDisk(disk, i, 1 + j, g);
                }
            }
        }
        
        // Paint all animating disks on top (so they render above stacks)
        for (int i = 0; i < rodArray.length; i++) {
            Stack<Disk> disksOnTop  = rodArray[i].getDisksOnTop();
            for (int j = 0; j < disksOnTop.size(); j++) {
                Disk disk = disksOnTop.get(j);
                if (disk.isAnimating()) {
                    paintAnimatingDisk(disk, g2);
                }
            }
        }
        
        // Paint dragged disk at cursor position if being dragged
        if (draggedDisk != null) {
            paintDraggedDisk(draggedDisk, dragMouseX, dragMouseY, g2);
        }
        
        // HUD - top area with better styling
        g2.setColor(Color.WHITE);
        java.awt.Font hudFont = new java.awt.Font("Monospaced", java.awt.Font.BOLD, 16);
        g2.setFont(hudFont);

        String movesLabel = "MOVEMENTS: " + movesMade;
        String timeLabel = "TIME: " + formatMillis(elapsedMillis);
        String piecesLabel = "PIECES: " + pieces;
        String speedLabel = "SPEED: " + speedMs;
        String minMovesLabel = "MIN MOVES: " + minimumMoves;

        // left
        g2.drawString(movesLabel, 12, 25);
        // center
        int centerX = getWidth() / 2 - g2.getFontMetrics().stringWidth(timeLabel) / 2;
        g2.drawString(timeLabel, centerX, 25);
        // right cluster
        int rightX = getWidth() - 12 - g2.getFontMetrics().stringWidth(minMovesLabel);
        g2.drawString(piecesLabel, rightX, 25);
        g2.drawString(speedLabel, rightX, 45);
        g2.drawString(minMovesLabel, rightX, 65);
        
        // Display move message feedback if recent
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastMoveMessageTime < MESSAGE_DURATION) {
            g2.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 14));
            if (lastMoveMessage.contains("Valid")) {
                g2.setColor(new Color(100, 255, 100)); // Green for valid
            } else {
                g2.setColor(new Color(255, 100, 100)); // Red for invalid
            }
            int messageX = getWidth() / 2 - g2.getFontMetrics().stringWidth(lastMoveMessage) / 2;
            g2.drawString(lastMoveMessage, messageX, getHeight() - 20);
        }
    }

    private String formatMillis(long ms) {
        long totalSeconds = ms / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
    
    /**
     * Find which disk is at the given coordinates (if any).
     * Returns the rod index and disk, or null if no disk found.
     */
    private int[] findDiskAtPoint(int x, int y) {
        Rod[] rodArray = rods.getRodArray();
        for (int r = 0; r < rodArray.length; r++) {
            Stack<Disk> stack = rodArray[r].getDisksOnTop();
            // Check from top (last) to bottom (first) — iterate in reverse
            for (int i = stack.size() - 1; i >= 0; i--) {
                Disk d = stack.get(i);
                int diskSize = d.getSize();
                int diskX = X_START + SIDE_GAP + ROD_GAP * r - (diskSize * Disk.THICKNESS / 2);
                int diskY = Y_END - Disk.THICKNESS * (i + 1);
                
                // Check if click is within disk bounds
                if (x >= diskX && x <= diskX + diskSize * Disk.THICKNESS &&
                    y >= diskY && y <= diskY + Disk.THICKNESS) {
                    return new int[]{r, i}; // rod index, disk index in stack
                }
            }
        }
        return null;
    }
    
    /**
     * Get the rod index at the given mouse x-coordinate.
     */
    private int getRodAtX(int x) {
        int[] rodXs = new int[] { 
            X_START + SIDE_GAP, 
            X_START + SIDE_GAP + ROD_GAP, 
            X_END - SIDE_GAP 
        };
        // Find closest rod
        int closestRod = 0;
        int minDist = Math.abs(x - rodXs[0]);
        for (int r = 1; r < rodXs.length; r++) {
            int dist = Math.abs(x - rodXs[r]);
            if (dist < minDist) {
                minDist = dist;
                closestRod = r;
            }
        }
        return closestRod;
    }
    
    /**
     * Inner class for mouse events (click/release).
     */
    private class DiskMouseListener implements MouseListener {
        @Override
        public void mousePressed(MouseEvent e) {
            int[] diskPos = findDiskAtPoint(e.getX(), e.getY());
            if (diskPos != null) {
                int rodIdx = diskPos[0];
                int diskIdx = diskPos[1];
                Stack<Disk> stack = rods.getRodArray()[rodIdx].getDisksOnTop();
                
                // Only allow dragging the top disk
                if (diskIdx == stack.size() - 1) {
                    draggedDisk = stack.get(diskIdx);
                    draggedFromRod = rodIdx;
                    dragMouseX = e.getX();
                    dragMouseY = e.getY();
                }
            }
        }
        
        @Override
        public void mouseReleased(MouseEvent e) {
            if (draggedDisk != null) {
                // Determine target rod
                int targetRod = getRodAtX(e.getX());
                
                // Validate and execute the move
                boolean moveValid = validateAndMoveDisk(draggedFromRod, targetRod);
                
                if (moveValid) {
                    movesMade++;
                    lastMoveMessage = "Valid move!";
                } else {
                    // Provide specific invalid move message
                    if (draggedFromRod == targetRod) {
                        lastMoveMessage = "Invalid move - same rod";
                    } else {
                        Rod[] rodArray = rods.getRodArray();
                        Stack<Disk> toStack = rodArray[targetRod].getDisksOnTop();
                        if (!toStack.isEmpty()) {
                            Disk topOfTo = toStack.peek();
                            if (topOfTo.getSize() < draggedDisk.getSize()) {
                                lastMoveMessage = "Cannot place larger disk on smaller disk";
                            } else {
                                lastMoveMessage = "Invalid move";
                            }
                        } else {
                            lastMoveMessage = "Invalid move";
                        }
                    }
                }
                lastMoveMessageTime = System.currentTimeMillis();
                
                draggedDisk = null;
                draggedFromRod = -1;
                update(); // repaint
            }
        }
        
        @Override
        public void mouseClicked(MouseEvent e) {}
        
        @Override
        public void mouseEntered(MouseEvent e) {}
        
        @Override
        public void mouseExited(MouseEvent e) {}
    }
    
    /**
     * Inner class for mouse motion (dragging).
     */
    private class DiskMouseMotionListener implements MouseMotionListener {
        @Override
        public void mouseDragged(MouseEvent e) {
            if (draggedDisk != null) {
                dragMouseX = e.getX();
                dragMouseY = e.getY();
                update(); // repaint to show dragging preview
            }
        }
        
        @Override
        public void mouseMoved(MouseEvent e) {}
    }
    
    /**
     * Validate and execute a manual disk move.
     * @return true if move was valid and executed, false otherwise.
     */
    private boolean validateAndMoveDisk(int fromRod, int toRod) {
        if (fromRod < 0 || fromRod >= rods.getRodArray().length ||
            toRod < 0 || toRod >= rods.getRodArray().length) {
            return false;
        }
        
        // If dragging from and to the same rod, it's an invalid move
        if (fromRod == toRod) {
            return false;
        }
        
        Rod[] rodArray = rods.getRodArray();
        Stack<Disk> fromStack = rodArray[fromRod].getDisksOnTop();
        Stack<Disk> toStack = rodArray[toRod].getDisksOnTop();
        
        if (fromStack.isEmpty()) {
            return false;
        }
        
        Disk disk = fromStack.peek();
        
        // Check if top of to-stack has a smaller disk (illegal move)
        if (!toStack.isEmpty()) {
            Disk topOfTo = toStack.peek();
            if (topOfTo.getSize() < disk.getSize()) {
                return false; // larger disk cannot go on smaller disk
            }
        }
        
        // Move is valid: pop from source, push to destination
        fromStack.pop();
        int destOrder = toStack.size() + 1;
        int diskSize = disk.getSize();
        int targetX = X_START + SIDE_GAP + ROD_GAP * toRod - (diskSize * Disk.THICKNESS / 2);
        int targetY = Y_END - Disk.THICKNESS * destOrder;
        disk.setTargetPosition(targetX, targetY);
        toStack.push(disk);
        
        // Repaint to show the animated move
        update();
        
        return true;
    }
    
    /**
     * The method that paints the rods and the platform using the Graphics object.
     * @param g The graphics object.
     */
    private void paintRods(Graphics g) {
        Graphics2D g2D = (Graphics2D) g;
        g2D.setStroke(new BasicStroke(THICKNESS));

        // Draw platform line (subtle)
        g2D.setColor(new Color(40, 40, 40, 120));
        g2D.fillRect(X_START, Y_END, X_END - X_START, 4);

        // Rod appearance values
        int rodWidth = 18;
        int arc = 16;
        Color rodFill = new Color(200, 100, 45);
        Color rodShade = new Color(30, 30, 30, 140);

        // Draw each rod as rounded rectangle with a shadow and outline
        int[] rodXs = new int[] { X_START + SIDE_GAP - rodWidth/2, X_START + SIDE_GAP + ROD_GAP - rodWidth/2, X_END - SIDE_GAP - rodWidth/2 };
        for (int rx : rodXs) {
            // shadow
            g2D.setColor(new Color(0,0,0,100));
            g2D.fillRoundRect(rx + 4, Y_END - ROD_LENGTH + 6, rodWidth, ROD_LENGTH, arc, arc);
            // rod
            g2D.setColor(rodFill);
            g2D.fillRoundRect(rx, Y_END - ROD_LENGTH, rodWidth, ROD_LENGTH, arc, arc);
            // outline
            g2D.setColor(Color.BLACK);
            g2D.drawRoundRect(rx, Y_END - ROD_LENGTH, rodWidth, ROD_LENGTH, arc, arc);
            // top cap
            g2D.fillOval(rx, Y_END - ROD_LENGTH - arc/2, rodWidth, arc);
            g2D.setColor(Color.BLACK);
            g2D.drawOval(rx, Y_END - ROD_LENGTH - arc/2, rodWidth, arc);
        }
    }

    /**
     * The method that paints a disk on the specified rod and the specified order.
     * @param toDraw The Disk object that will be drawn.
     * @param rodNumber The specific rod that the Disk will be painted on.
     * @param order The order of the Disk on the specified rod.
     * @param g The graphics object.
     */
    private void paintDisk(Disk toDraw, int rodNumber, int order, Graphics g) {
        int diskSize = toDraw.getSize();
        Graphics2D g2D = (Graphics2D) g;
        g2D.setStroke(new BasicStroke(THICKNESS - 1));
        int drawX = X_START + SIDE_GAP + ROD_GAP * rodNumber - (diskSize * Disk.THICKNESS / 2);
        int drawY = Y_END - Disk.THICKNESS * order;

        // draw shadow
        g2D.setColor(new Color(0,0,0,80));
        g2D.fillRoundRect(drawX + 4, drawY + 6, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);

        // draw disk body
        g2D.setColor(COLOR_ARRAY[Math.max(0, COLOR_ARRAY.length - diskSize)]);
        g2D.fillRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
        g2D.setColor(Color.BLACK);
        g2D.drawRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
    }

    /**
     * Paint a disk that is currently animating (use its current coordinates).
     */
    private void paintAnimatingDisk(Disk toDraw, Graphics g) {
        int diskSize = toDraw.getSize();
        Graphics2D g2D = (Graphics2D) g;
        g2D.setStroke(new BasicStroke(THICKNESS - 1));
        int drawX = toDraw.getCurrentX();
        int drawY = toDraw.getCurrentY();

        // shadow
        g2D.setColor(new Color(0,0,0,100));
        g2D.fillRoundRect(drawX + 4, drawY + 6, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);

        // disk
        g2D.setColor(COLOR_ARRAY[Math.max(0, COLOR_ARRAY.length - diskSize)]);
        g2D.fillRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
        g2D.setColor(Color.BLACK);
        g2D.drawRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
    }
    
    /**
     * Paint a disk being dragged by the mouse (with semi-transparency).
     */
    private void paintDraggedDisk(Disk toDraw, int mouseX, int mouseY, Graphics g) {
        int diskSize = toDraw.getSize();
        Graphics2D g2D = (Graphics2D) g;
        g2D.setStroke(new BasicStroke(THICKNESS - 1));
        int drawX = mouseX - (diskSize * Disk.THICKNESS / 2);
        int drawY = mouseY - Disk.THICKNESS / 2;

        // shadow
        g2D.setColor(new Color(0,0,0,80));
        g2D.fillRoundRect(drawX + 4, drawY + 6, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);

        // disk with slight transparency
        g2D.setColor(COLOR_ARRAY[Math.max(0, COLOR_ARRAY.length - diskSize)]);
        g2D.setComposite(java.awt.AlphaComposite.getInstance(java.awt.AlphaComposite.SRC_OVER, 0.8f));
        g2D.fillRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
        g2D.setComposite(java.awt.AlphaComposite.getInstance(java.awt.AlphaComposite.SRC_OVER, 1.0f));
        g2D.setColor(Color.BLACK);
        g2D.drawRoundRect(drawX, drawY, diskSize * Disk.THICKNESS, Disk.THICKNESS, 8, 8);
    }
}