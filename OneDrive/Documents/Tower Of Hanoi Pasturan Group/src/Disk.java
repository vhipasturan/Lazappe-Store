/**
 * This class represents a Disk with a certain size.
 * @author ang
 * @version 1.0
 */

public class Disk { 
    //Constants 
    protected static final int THICKNESS = 18;
    
    // Instance Variables
    private int size;
    private int currentX;
    private int currentY;
    private int startX;
    private int startY;
    private int targetX;
    private int targetY;
    private boolean isAnimating;
    private long animationStartTime;
    // Animation duration in milliseconds. Made adjustable by UI via MainFrame.
    public static int ANIMATION_DURATION = 600;
    // Bezier control point for curved path
    private int controlX;
    private int controlY;
    
    /**
     * Initializes a disk with a certain size.
     * @param size The size of the disk.
     */
    public Disk(int size) {
        this.size = size;
    }
    
    /**
     * Returns the size of the specific disk.
     * @return The size of the specific disk.
     */
    public int getSize() {
        return size;
    }
    
    public void setPosition(int x, int y) {
        this.currentX = x;
        this.currentY = y;
        this.targetX = x;
        this.targetY = y;
        this.startX = x;
        this.startY = y;
        this.isAnimating = false;
    }
    
    public void setTargetPosition(int x, int y) {
        this.startX = this.currentX;
        this.startY = this.currentY;
        this.targetX = x;
        this.targetY = y;
        this.animationStartTime = System.currentTimeMillis();
        // compute quadratic Bezier control point (lift up in Y)
        int midX = (startX + targetX) / 2;
        int dx = Math.abs(targetX - startX);
        int lift = Math.max(40, Math.min(160, dx / 2 + (THICKNESS - size) * 6));
        int topY = Math.min(startY, targetY);
        this.controlX = midX;
        this.controlY = topY - lift;
        this.isAnimating = true;
    }
    
    public void updateAnimation() {
        if (!isAnimating) return;
        
        long elapsed = System.currentTimeMillis() - animationStartTime;
        float t = Math.min(1.0f, (float)elapsed / (float)ANIMATION_DURATION);

        // Smooth cubic ease in/out
        float easeT = t < 0.5f ? 4 * t * t * t : 1 - (float)Math.pow(-2 * t + 2, 3) / 2f;

        // Quadratic Bézier interpolation: B(t) = (1-t)^2 * P0 + 2(1-t)t * P1 + t^2 * P2
        float u = 1 - easeT;
        float b0 = u * u;
        float b1 = 2 * u * easeT;
        float b2 = easeT * easeT;

        currentX = (int)(b0 * startX + b1 * controlX + b2 * targetX);
        currentY = (int)(b0 * startY + b1 * controlY + b2 * targetY);

        // Check if animation is complete
        if (t >= 1.0f) {
            currentX = targetX;
            currentY = targetY;
            isAnimating = false;
        }
    }
    
    public boolean isAnimating() {
        return isAnimating;
    }
    
    public int getCurrentX() {
        return currentX;
    }
    
    public int getCurrentY() {
        return currentY;
    }
}