package org.Task1;

import java.util.Scanner;

public class Question6 {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the number of years elapsed since a BC or AD year: ");
        int yearsPassed = scanner.nextInt();

        System.out.print("Enter the time (BC or AD): ");
        String era = scanner.next();

        System.out.print("Enter the year: ");
        int year = scanner.nextInt();

        int currentYear;

        if (era.equalsIgnoreCase("BC")) {

            if (yearsPassed >= year) {
                currentYear = yearsPassed - year;
                System.out.println("Years from " + year + " BC to " + currentYear + " AD: " + yearsPassed + " years");
            } else {
                currentYear = year - yearsPassed;
                System.out.println("Years from " + year + " BC to " + currentYear + " BC: " + yearsPassed + " years");
            }
        } else {
            currentYear = year + yearsPassed;
            if (currentYear > 2026) {
                System.out.println("Error: Invalid future year.");
            } else {
                System.out.println("Years from " + year + " AD to " + currentYear + " AD: " + yearsPassed + " years");
            }
        }
    }
}
