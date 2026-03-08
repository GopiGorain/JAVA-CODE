package assignment2;

public class TowerOfHanoi {
    public static void solveHanoi(int n, char fromRod, char toRod, char auxRod) {
        if (n == 1) {
            System.out.println("Move disk 1 from rod " + fromRod + " to rod " + toRod);
            return;
        }
        // Move top n-1 disks from 'fromRod' to 'auxRod' using 'toRod' as auxiliary
        solveHanoi(n - 1, fromRod, auxRod, toRod);

        // Move the nth disk from 'fromRod' to 'toRod'
        System.out.println("Move disk " + n + " from rod " + fromRod + " to rod " + toRod);

        // Move the n-1 disks from 'auxRod' to 'toRod' using 'fromRod' as auxiliary
        solveHanoi(n - 1, auxRod, toRod, fromRod);
    }

    public static void main(String[] args) {
        int numberOfDisks = 3; // Change this value to solve for different number of disks
        solveHanoi(numberOfDisks, 'A', 'C', 'B'); // A, B and C are names of rods
    }
}

