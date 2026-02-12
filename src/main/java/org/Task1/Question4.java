package org.Task1;

import java.util.Scanner;

public class Question4 {
    public static void main(String [] args){

    }

    public static void analyzeSemesterGrades() {
        Scanner scanner = new Scanner(System.in);
        double[] grades = new double[6];
        boolean hasFailed = false;
        double sum = 0;

        System.out.println(" enter your 6 module grades :");

        for (int i = 0; i < 6; i++) {
            System.out.printf("Grade for module %d: ", (i + 1));
            double grade;


            while (true) {
                if (scanner.hasNextDouble()) {
                    grade = scanner.nextDouble();
                    if (grade >= 0 && grade <= 100) {
                        break;
                    } else {
                        System.out.print("Please enter a number between 0 and 100: ");
                    }
                } else {
                    System.out.print(" Please enter a number: ");
                    scanner.next();
                }
            }

            grades[i] = grade;
            sum += grade;

            if (grade < 50) {
                hasFailed = true;
            }
        }


        double average = sum / 6;


        System.out.println("------------------");
        System.out.printf("Average grade: %.1f%%\n", average);

        String classification;

        if (average >= 75) {
            classification = "DISTINCTION";
        } else if (average >= 65) {
            classification = "CREDIT";
        } else if (average >= 50) {
            classification = "GENERAL PASS";
        } else {
            classification = "FAIL";
        }

        System.out.println("Classification: " + classification);


        if (hasFailed) {
            System.out.println("\nYou did not pass in one or more modules, Please work hard next time.");

        } else {
            System.out.println("\nWell done — you passed all modules!");
        }

    }


}
