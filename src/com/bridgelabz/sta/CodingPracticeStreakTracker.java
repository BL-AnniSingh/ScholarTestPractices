package com.bridgelabz.sta;

import java.util.Scanner;

public class CodingPracticeStreakTracker {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of days!!");
        int days = sc.nextInt();

        int excellent=0;
        int moderate=0;
        int weak=0;

        for(int i=1;i<=days;i++) {
            System.out.println("Day"+i+"-Enter problem solved:");
            int solved = sc.nextInt();

            if(solved>=5){
                excellent++;
            } else if (solved>=2) {
               moderate++;
            }
            else {
                weak++;
            }
        }
        System.out.println("\n Excellent Days: "+excellent);
        System.out.println("Moderate Days: "+moderate);
        System.out.println("Weak Days: "+weak);

        //Final result
        if(excellent>=days/2){
            System.out.println("Strong Scholer Candidate...");
        } else if (weak>excellent) {
            System.out.println("Needs Improvement...");

        }
        else {
            System.out.println("Average consistenccy...");
        }
    }
}
