package com.bridgelabz.sta;

import java.util.Scanner;

public class LabAttendanceBonus {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of lab session:");
        int noOfSession = sc.nextInt();

        int totalPoints =0;

        for (int i = 1; i <= noOfSession; i++) {
            System.out.println("Number of session you attended:" + noOfSession);
            System.out.println("Enter 1 if present ,0 if absent::");
            int present = sc.nextInt();

            System.out.println("Enter 1 if submitted lab asssignment ,0 if not submitted::");
            int isSubmitted = sc.nextInt();

            totalPoints += present;
            totalPoints += isSubmitted;
        }
        int maxPoint=2*noOfSession;

        double goldCriteria=0.8*maxPoint;
        double silverCriteria=0.6*maxPoint;

        System.out.println("Total points for this lab is:" + totalPoints);

        if(totalPoints>=goldCriteria) {
            System.out.println("Gold Badge");
        } else if (totalPoints>=silverCriteria) {
            System.out.println("Silver Badge");

        }
        else {
            System.out.println("No Badge");
        }

    }
}
