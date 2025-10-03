package com.pluralsight;

import java.util.Arrays;
//import java.util.Scanner;

public class TestStatistics {

    // private final Scanner getInput = new Scanner(System.in);

    public static void main(String[] args) {

        double average = 0;
        int[] scores;

        // printing scores
        System.out.println("The test scores are: ");

        scores = getScores();
        Arrays.sort(scores);

        for (int score : scores) {
            System.out.println(score);
        }

        //calculate and print average
        for (int score : scores) {
            average += score;
        }
        average = average/scores.length;

        System.out.printf("The average of these scores is: %.2f\n", average);

        //print highest
        System.out.printf("The highest score is: %d\n", scores[scores.length - 1]);

        //print lowest
        System.out.printf("The lowest score is: %d\n", scores[0]);


    }

    private static int[] getScores() {
        return new int[]{12, 98, 87, 38, 68, 90, 82, 96, 99, 74};
    }



}
