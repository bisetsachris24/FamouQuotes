package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {

        Scanner theScanner = new Scanner(System.in);

        String[] famousQuotes = {
                "Stay hungry, stay foolish.",
                "The only limit is your mind.",
                "Dream big and dare to fail.",
                "Success is not final, failure is not fatal.",
                "Believe you can and you're halfway there.",
                "Do something today your future self will thank you for.",
                "Hard work beats talent.",
                "Don’t watch the clock; do what it does. Keep going.",
                "Push yourself, because no one else will.",
                "Great things never come from comfort zones."
        };

        try {
            System.out.print("Enter a number between 1 and 10: ");
            int choice = theScanner.nextInt();

            System.out.println(famousQuotes[choice - 1]);

        } catch (Exception e) {
            System.out.println("Invalid number! Please choose between 1 and 10.");
        }
    }
}