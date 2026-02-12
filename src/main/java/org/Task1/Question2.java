package org.Task1;

import java.util.Scanner;

public class Question2 {
    public static void main(String [] args){

    }
    public void age(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Age");

        int age = scanner.nextInt();

        int year = 2026;

        if((year-age)>1995){
            System.out.println("You are a gen z");
        }
        else if((year-age)>1970 && (year-age) <1995){
            System.out.println("You are a millennial");
        }

        else{
            System.out.println("You are an old generation");
        }
    }
}
