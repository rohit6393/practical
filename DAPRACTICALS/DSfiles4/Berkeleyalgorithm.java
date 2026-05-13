package berkeleyalgorithm;

import java.util.Random;

public class BerkeleyAlgorithm {

    public static void main(String[] args) {

        Random r = new Random();

        int[] clocks = new int[4];

        for (int i = 0; i < clocks.length; i++) {
            clocks[i] = r.nextInt(90) + 10;
        }

        System.out.println("Initial Clock Times:");

        for (int i = 0; i < clocks.length; i++) {
            System.out.println("Node " + (i + 1) + " : " + clocks[i]);
        }

        int total = 0;

        for (int time : clocks) {
            total += time;
        }

        double average = (double) total / clocks.length;

        System.out.println("\nAverage Time : " + average);

        System.out.println("\nClock Adjustments:");

        for (int i = 0; i < clocks.length; i++) {
            double offset = average - clocks[i];
            System.out.println("Node " + (i + 1) + " needs adjustment of " + offset);
        }

        System.out.println("\nSynchronized Clock Times:");

        for (int i = 0; i < clocks.length; i++) {
            clocks[i] = (int) average;
            System.out.println("Node " + (i + 1) + " : " + clocks[i]);
        }
    }
}