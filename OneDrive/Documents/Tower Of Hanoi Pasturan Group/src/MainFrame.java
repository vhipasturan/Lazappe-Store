/**
 * The main framwe establishing the GUI.
 * @author ang
 * @version 1.0
 */

import java.util.LinkedList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import java.awt.Color;

public class MainFrame extends JFrame {    
    //Constants
    private static final int FRAME_WIDTH = 600;
    private static final int FRAME_HEIGHT = 500;
    private static final int RODS_WIDTH = 550;
    private static final int RODS_HEIGHT = 400;
    private static final int INITIAL_NUMBER_OF_DISKS = 4;
    private static final int INITIAL_ROD = 0;
    private static final String TITLE = "Towers of Hanoi by Pasturan Group";
    private static final String DISK_NUMBER_LABEL = "Select the number of disks:";
    private static final int DELAY = 20; // per-frame delay for smooth animation
    
    //Instance Variables
    private JPanel panel;
    private JButton playManuallyButton;
    private JButton solveButton;
    private JButton startButton;
    private JButton nextButton;
    private JButton animateButton;
    private JButton pauseButton;
    private JSlider speedSlider;
    private JLabel diskNumberLabel;
    private JComboBox<Integer> diskNumberSelection;
    private JComponent mainComponent;
    private Rods rods;
    private Timer timer;
    private LinkedList<Integer> movesToSolve;
    private boolean animateSingleMove = false;
    private boolean paused = false;
    private boolean isManualMode = false;
    private int movesMade = 0;
    private long startTime = 0;
     
    /**
     * Constructor of the main frame.
     */
    public MainFrame() {
        rods = new Rods(INITIAL_NUMBER_OF_DISKS, INITIAL_ROD);
        createComponents();
        setTitle(TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setBackground(new Color(82, 140, 170));
        setVisible(true);
    }
    
    /**
     * Creates the smaller GUI elements and adds them to the frame.
     */
    private void createComponents() {
        timer = new Timer(DELAY, new AnimationListener());
        
        playManuallyButton = new JButton("Play Manually");
        playManuallyButton.addActionListener(new PlayManuallyButtonListener());
        
        solveButton = new JButton("Solve");
        solveButton.addActionListener(new SolveButtonListener());
        
        startButton = new JButton("Start");
        startButton.addActionListener(new StartButtonListener());
        nextButton = new JButton("Next");
        animateButton = new JButton("Animate");
        nextButton.addActionListener(new NextButtonListener());
        animateButton.addActionListener(new AnimateButtonListener());
        
        panel = new JPanel();
        panel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 15));
        panel.setBackground(new Color(82, 140, 170));
        
        mainComponent = new MainComponent(rods);
        mainComponent.setPreferredSize(new Dimension(RODS_WIDTH, RODS_HEIGHT));
        ((MainComponent) mainComponent).setPieces(INITIAL_NUMBER_OF_DISKS);
        ((MainComponent) mainComponent).setSpeedMs(Disk.ANIMATION_DURATION);
        
        panel.add(mainComponent);
        
        // Control panel below
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));
        controlPanel.setBackground(new Color(82, 140, 170));
        
        diskNumberLabel = new JLabel(DISK_NUMBER_LABEL);
        diskNumberLabel.setForeground(Color.WHITE);
        diskNumberLabel.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 12));
        
        diskNumberSelection = new JComboBox<Integer>(new Integer[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12});
        diskNumberSelection.setSelectedItem(4);
        diskNumberSelection.addActionListener(new DiskNumberChoiceListener());
        diskNumberSelection.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 11));
        
        rods.solveTowersOfHanoi(rods.getRodArray()[INITIAL_ROD].getDisksOnTop().size(), INITIAL_ROD, 1, 2);
        rods.initializeRods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
        
        // set minimum moves in component
        int minMoves = Rods.calculateMinimumMoves((int) diskNumberSelection.getSelectedItem());
        ((MainComponent) mainComponent).setMinimumMoves(minMoves);
        
        // Style buttons with monospace bold font and beveled border
        java.awt.Font buttonFont = new java.awt.Font("Monospaced", java.awt.Font.BOLD, 11);
        styleButton(playManuallyButton, buttonFont);
        styleButton(solveButton, buttonFont);
        styleButton(startButton, buttonFont);
        styleButton(nextButton, buttonFont);
        styleButton(animateButton, buttonFont);
        
        pauseButton = new JButton("Pause");
        pauseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (paused) {
                    timer.start();
                    pauseButton.setText("Pause");
                    paused = false;
                } else {
                    timer.stop();
                    pauseButton.setText("Resume");
                    paused = true;
                }
            }
        });
        styleButton(pauseButton, buttonFont);

        speedSlider = new JSlider(JSlider.HORIZONTAL, 100, 2000, Disk.ANIMATION_DURATION);
        speedSlider.setMajorTickSpacing(500);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        speedSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                Disk.ANIMATION_DURATION = speedSlider.getValue();
            }
        });
        speedSlider.setPreferredSize(new Dimension(200, 60));
        speedSlider.setBackground(new Color(82, 140, 170));
        speedSlider.setForeground(Color.WHITE);
        
        controlPanel.add(diskNumberLabel);
        controlPanel.add(diskNumberSelection);
        controlPanel.add(playManuallyButton);
        controlPanel.add(solveButton);
        controlPanel.add(startButton);
        controlPanel.add(nextButton);
        controlPanel.add(animateButton);
        controlPanel.add(pauseButton);
        controlPanel.add(speedSlider);
        
        panel.add(controlPanel);
        add(panel);
    }
    
    /**
     * Helper method to style a button with beveled appearance.
     */
    private void styleButton(JButton button, java.awt.Font font) {
        button.setFont(font);
        button.setBackground(new Color(200, 200, 200));
        button.setForeground(Color.BLACK);
        button.setBorder(new javax.swing.border.BevelBorder(javax.swing.border.BevelBorder.RAISED));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(90, 32));
    }
    
    /**
     * Inner class for the ActionListener used by the play manually button.
     */
    private class PlayManuallyButtonListener implements ActionListener {
        /**
         * Initializes the game for manual play mode.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            timer.stop();
            isManualMode = true;
            movesMade = 0;
            startTime = 0;
            rods = new Rods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            ((MainComponent) mainComponent).updateRods(rods);
            ((MainComponent) mainComponent).setMovesMade(0);
            ((MainComponent) mainComponent).setElapsedMillis(0);
            // Don't solve the puzzle - just initialize rods
            rods.initializeRods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            animateSingleMove = false;
            // Start timer to track time and animation
            startTime = System.currentTimeMillis();
            timer.start();
        }
    }
    
    /**
     * Inner class for the ActionListener used by the solve button.
     */
    private class SolveButtonListener implements ActionListener {
        /**
         * Initializes and starts the automatic solve animation.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            timer.stop();
            isManualMode = false;
            movesMade = 0;
            startTime = 0;
            rods = new Rods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            ((MainComponent) mainComponent).updateRods(rods);
            ((MainComponent) mainComponent).setMovesMade(0);
            ((MainComponent) mainComponent).setElapsedMillis(0);
            rods.solveTowersOfHanoi(rods.getRodArray()[INITIAL_ROD].getDisksOnTop().size(), INITIAL_ROD, 1, 2);
            rods.initializeRods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            animateSingleMove = false;
            startTime = System.currentTimeMillis();
            timer.start();
        }
    }
    
    /**
     * Inner class for the ActionListener used by the start button.
     */
    private class StartButtonListener implements ActionListener {
        /**
         * Initializes and starts the game animation.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            timer.stop();
            movesMade = 0;
            startTime = 0;
            rods = new Rods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            ((MainComponent) mainComponent).updateRods(rods);
            ((MainComponent) mainComponent).setMovesMade(0);
            ((MainComponent) mainComponent).setElapsedMillis(0);
            rods.solveTowersOfHanoi(rods.getRodArray()[INITIAL_ROD].getDisksOnTop().size(), INITIAL_ROD, 1, 2);
            rods.initializeRods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            animateSingleMove = false;
            startTime = System.currentTimeMillis();
            timer.start();
        }
    }
    
    /**
     * Inner class for the ActionListener used by the next button.
     */
    private class NextButtonListener implements ActionListener {
        /**
         * Performs a move to solve the Towers of Hanoi Problem.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            timer.stop();
            movesToSolve = rods.getMovesToSolve();
            if (!movesToSolve.isEmpty()) {
                int from = movesToSolve.removeFirst();
                int to = movesToSolve.removeFirst();
                rods.moveDisk(from, to);
                movesMade++;
                if (startTime == 0) startTime = System.currentTimeMillis();
                animateSingleMove = true;
                timer.start();
            }
        }
    }
    
    /**
     * Inner class for the ActionListener used by the animate button.
     */
    private class AnimateButtonListener implements ActionListener {
        /**
         * Triggers the animation process.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            movesToSolve = rods.getMovesToSolve();
            if (!movesToSolve.isEmpty()) {
                animateSingleMove = false;
                timer.start();
            }
        }
    }
    
    /**
     * Inner class for the ActionListener used by the timer.
     */
    private class AnimationListener implements ActionListener {
        /**
         * Animates the disk in a way to solve the Towers of Hanoi problem.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            // If any disk is currently animating, update all disks animations and repaint.
            boolean anyAnimating = false;
            for (Rod rod : rods.getRodArray()) {
                for (Disk d : rod.getDisksOnTop()) {
                    if (d.isAnimating()) {
                        d.updateAnimation();
                        anyAnimating = true;
                    }
                }
            }

            // update HUD values for component before repaint
            long elapsed = (startTime == 0) ? 0 : (System.currentTimeMillis() - startTime);
            
            // Update move counter from MainComponent (for mouse-made moves)
            movesMade = ((MainComponent) mainComponent).getMovesMade();
            
            ((MainComponent) mainComponent).setMovesMade(movesMade);
            ((MainComponent) mainComponent).setElapsedMillis(elapsed);
            ((MainComponent) mainComponent).setPieces((int) diskNumberSelection.getSelectedItem());
            ((MainComponent) mainComponent).setSpeedMs(Disk.ANIMATION_DURATION);
            ((MainComponent) mainComponent).update();

            if (!anyAnimating) {
                // No disk is animating: start the next move if available
                movesToSolve = rods.getMovesToSolve();
                if (!movesToSolve.isEmpty()) {
                    int from = movesToSolve.removeFirst();
                    int to = movesToSolve.removeFirst();
                    rods.moveDisk(from, to);
                    movesMade++;
                    ((MainComponent) mainComponent).setMovesMade(movesMade);
                    if (startTime == 0) startTime = System.currentTimeMillis();
                } else {
                    // No moves left
                    timer.stop();
                }

                if (animateSingleMove) {
                    // stop after one move finished
                    timer.stop();
                    animateSingleMove = false;
                }
            }
        }
    } 
    
    /**
     * Inner class for the ActionListener used by the combo box.
     */
    private class DiskNumberChoiceListener implements ActionListener {
        /**
         * Changes the disk number according to the selected number on the combo box.
         * @param event The action event.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            timer.stop();
            timer = new Timer(DELAY, new AnimationListener());
            rods = new Rods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            ((MainComponent) mainComponent).updateRods(rods);
                // reset HUD and counters
                movesMade = 0;
                startTime = 0;
                ((MainComponent) mainComponent).setMovesMade(movesMade);
                ((MainComponent) mainComponent).setElapsedMillis(0);
                ((MainComponent) mainComponent).setPieces((int) diskNumberSelection.getSelectedItem());
            rods.solveTowersOfHanoi(rods.getRodArray()[INITIAL_ROD].getDisksOnTop().size(), INITIAL_ROD, 1, 2);
            rods.initializeRods((int) diskNumberSelection.getSelectedItem(), INITIAL_ROD);
            int minMoves = Rods.calculateMinimumMoves((int) diskNumberSelection.getSelectedItem());
            ((MainComponent) mainComponent).setMinimumMoves(minMoves);
        }
    } 
}
