package org.example;
import java.util.Scanner;
public class GradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Marks = ");
        int marks = input.nextInt();

        String  printMessage = (marks<=100 && marks>=90) ? "A : Well done" :
                               (marks<=89 && marks>=80) ? "B : Well done" :
                               (marks<=79 && marks>=70) ? "C : Needs improvement" :
                               (marks<=69 && marks>=60) ? "D : Needs improvement" : "F : Failed";

        System.out.println(printMessage);

    }
}