package org.example;

public class App {
    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {

            // Join all names with ", "
            String joinedNames = String.join(", ", args);

            // Print greeting
            System.out.println("Hello, " + joinedNames + "!");
        }
    }
}