package org.Task1;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args){

    }
    public void userInput(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first name");
        String firstname = scanner.nextLine().trim();

        System.out.println("Enter your Lastname");
        String lastname = scanner.nextLine().trim();


        if (firstname.startsWith("a") || firstname.startsWith("e") || firstname.startsWith("i") ||firstname.startsWith("o") || firstname.startsWith("u")
                && lastname.startsWith("a") || lastname.startsWith("e") || lastname.startsWith("i") ||lastname.startsWith("o") || lastname.startsWith("u")){
            System.out.println("You are an absolute vowelist");
        }

        else if(firstname.startsWith("a") || firstname.startsWith("e") || firstname.startsWith("i") ||firstname.startsWith("o") || firstname.startsWith("u")
                || lastname.startsWith("a") || lastname.startsWith("e") || lastname.startsWith("i") ||lastname.startsWith("o") || lastname.startsWith("u")){
            System.out.println("you are a vowelist");
        }
        else{
            System.out.println("you are an anti-vowel person!");
        }
    }


}
