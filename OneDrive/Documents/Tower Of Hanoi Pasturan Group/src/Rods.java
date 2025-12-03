/**
 * This class represents the Rods consisting of three seperate Rod with disks on top. It involves
 * methods to move the disks from one rod to another in certain patterns.
 * @author ang
 * @version 1.0
 */

import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class Rods {
    //Constants
    private static final int NUMBER_OF_RODS = 3;
    
    //Instance Variables
    private Rod[] rodArray;
    private LinkedList<Integer> movesToSolve;
    private Queue<String> moveLog; // stores move history in FIFO order
    
    /**
     * The constructor of the Rods class. Takes the disk number and the initial rod, the rod 
     * where the disks will be at the beginning, as parameters.
     * @param numberOfDisks The number of disks on the platform.
     * @param initialRod The rod where the disks will be at the beginning.
     */
    public Rods(int numberOfDisks, int initialRod) {
        Rod initial = new Rod(numberOfDisks);
        rodArray = new Rod[NUMBER_OF_RODS];
        for (int i = 0; i < NUMBER_OF_RODS; i++) {
            if (i == initialRod) {
                rodArray[i] = initial;
            } else { 
                rodArray[i] = new Rod();
            }
        }
        rodArray[initialRod] = initial;
        movesToSolve = new LinkedList<Integer>();
        moveLog = new LinkedList<String>(); // FIFO queue for move history
        layoutDiskPositions();
    }
    
    /**
     * A method that is similar to the constructor, it initializes the platform but it 
     * does not change other data structures.
     * @param numberOfDisks The number of disks on the platform.
     * @param initialRod The rod where the disks will be at the beginning.
     */
    public void initializeRods(int numberOfDisks, int initialRod) {
        Rod initial = new Rod(numberOfDisks);
        rodArray = new Rod[NUMBER_OF_RODS];
        for (int i = 0; i < NUMBER_OF_RODS; i++) {
            if (i == initialRod) {
                rodArray[i] = initial;
            } else { 
                rodArray[i] = new Rod();
            }
        }
        rodArray[initialRod] = initial;
        layoutDiskPositions();
    }
    
    /**
     * Returns the array of three seperate rods.
     * @return The array of three seperate rods.
     */
    public Rod[] getRodArray() {
        return rodArray;
    }
    
    /**
     * Moves the disk on top of one rod to the top of another rod.
     * @param from The rod that the disk is taken.
     * @param destination The rod that the disk is given.
     */
    /**
     * Moves the disk on top of one rod to the top of another rod with animation.
     * @param from The rod that the disk is taken from.
     * @param destination The rod that the disk is moved to.
     * @return The disk that was moved, or null if no disk was moved.
     */
    public Disk moveDisk(int from, int destination) {
        if (from < 0 || from >= rodArray.length || destination < 0 || destination >= rodArray.length) {
            return null;
        }
        
        Stack<Disk> fromStack = rodArray[from].getDisksOnTop();
        if (!fromStack.isEmpty()) {
            Disk disk = fromStack.pop();
            // calculate destination coordinates
            int destOrder = rodArray[destination].getDisksOnTop().size() + 1;
            int diskSize = disk.getSize();
            int targetX = MainComponent.X_START + MainComponent.SIDE_GAP + MainComponent.ROD_GAP * destination - (diskSize * Disk.THICKNESS / 2);
            int targetY = MainComponent.Y_END - Disk.THICKNESS * destOrder;

            // set animation target and push onto destination stack
            disk.setTargetPosition(targetX, targetY);
            rodArray[destination].getDisksOnTop().push(disk);
            return disk;
        } else {
            System.out.println("Rod is empty, no disks to move...");
            return null;
        }          
    }

    /**
     * Layouts initial disk positions according to MainComponent constants.
     */
    private void layoutDiskPositions() {
        for (int r = 0; r < rodArray.length; r++) {
            Stack<Disk> stack = rodArray[r].getDisksOnTop();
            for (int i = 0; i < stack.size(); i++) {
                Disk d = stack.get(i);
                int order = i + 1;
                int diskSize = d.getSize();
                int x = MainComponent.X_START + MainComponent.SIDE_GAP + MainComponent.ROD_GAP * r - (diskSize * Disk.THICKNESS / 2);
                int y = MainComponent.Y_END - Disk.THICKNESS * order;
                d.setPosition(x, y);
            }
        }
    }
    
    /**
     * Moves the disks in a certain recursive pattern such that the Towers of Hanoi problem
     * is properly solved.
     * @param disksOnTop The number of disks on the starting rod.
     * @param from The rod, where the disks are at the beginning.
     * @param spare The rod that is neither from nor destination.
     * @param destination The rod, where the disks will be at the end.
     */
    /**
     * Solves the Towers of Hanoi problem and records the moves.
     * @param disksOnTop The number of disks to move.
     * @param from The source rod.
     * @param spare The auxiliary rod.
     * @param destination The target rod.
     */
    public void solveTowersOfHanoi(int disksOnTop, int from, int spare, int destination) {
        if (disksOnTop >= 1) {
            solveTowersOfHanoi(disksOnTop - 1, from, destination, spare);
            // Only record the move, don't execute it yet
            movesToSolve.addLast(from);
            movesToSolve.addLast(destination);
            solveTowersOfHanoi(disksOnTop - 1, spare, from, destination);
        } 
    }
    
    /**
     * Returns a data structure containing the certain moves to solve the Towers of Hanoi
     * problem.
     * @return A list containing the certain moves to solve the Towers of Hanoi problem.
     */
    public LinkedList<Integer> getMovesToSolve() {
        return movesToSolve;
    }
    
    /**
     * Returns the move log Queue (FIFO order for viewing history).
     * @return Queue of move descriptions.
     */
    public Queue<String> getMoveLog() {
        return moveLog;
    }
    
    /**
     * Adds a move description to the move log.
     * @param moveDescription The description of the move.
     */
    public void addMoveToLog(String moveDescription) {
        moveLog.offer(moveDescription);
    }
    
    /**
     * Calculates the minimum number of moves needed to solve the puzzle.
     * Formula: 2^n - 1, where n is the number of disks.
     * @param numberOfDisks The number of disks.
     * @return The minimum number of moves.
     */
    public static int calculateMinimumMoves(int numberOfDisks) {
        return (int) Math.pow(2, numberOfDisks) - 1;
    }
}