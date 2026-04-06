package org.example;

public class App {
    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {

            String result = "";

            // Enhanced for loop to build string
            for (String name : args) {
                result += name + ", ";
            }

            // Remove trailing ", " using substring
            result = result.substring(0, result.length() - 2);

            // Final output
            System.out.println("Hello, " + result + "!");
        }
    }
}