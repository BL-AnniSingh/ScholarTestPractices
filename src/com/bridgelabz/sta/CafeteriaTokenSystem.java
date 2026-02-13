package com.bridgelabz.sta;

import java.util.Scanner;

public class CafeteriaTokenSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Read number of days
        System.out.println("Please enter the number of days:");
        int days = sc.nextInt();
        int totalPoints = 0;
        for (int i = 1; i <= days; i++) {
            System.out.println("If you want breakfast then enter 1 else enter 0");
            int breakFast = sc.nextInt();
            System.out.println("If you want lunch then enter 1 else enter 0");
            int lunch = sc.nextInt();
            // calculate points
            if (breakFast == 1 && lunch == 1) {
                totalPoints += 2;
            } else if (breakFast == 1 || lunch == 1) {
                totalPoints += 1;
            }
        }
        // Decide user type AFTER loop
        if (totalPoints >= 2 * days) {
            System.out.println("Regular canteen user!!!");
        } else if (totalPoints >= days) {
            System.out.println("Occasional user!!!");
        } else {
            System.out.println("Rare User!!!");
        }
    }
}
