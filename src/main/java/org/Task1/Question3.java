package org.Task1;

public class Question3 {
    public static int calculateAge(String birthDate, String currentDate) {

        String [] birthParts = birthDate.split("/");
        int birthDay   = Integer.parseInt(birthParts[0]);
        int birthMonth = Integer.parseInt(birthParts[1]);
        int birthYear  = Integer.parseInt(birthParts[2]);


        String[] currParts = currentDate.split("/");
        int currDay   = Integer.parseInt(currParts[0]);
        int currMonth = Integer.parseInt(currParts[1]);
        int currYear  = Integer.parseInt(currParts[2]);


        int age = currYear - birthYear;


        if (currMonth < birthMonth ||
                (currMonth == birthMonth && currDay < birthDay)) {
            age = age - 1;
        }

        return age;
    }


    public static void main(String [] args){
        String today = "12/02/2026";


        System.out.println("Birth 15/03/2000 → " + calculateAge("15/03/2000", today));

    }

}
