package org.example;

public class App {
    public static void main(String[] args) {

        String name;

        // If user provides argument
        if (args.length > 0) {
            name = args[0];
        } else {
            name = "World"; // default value
        }

        System.out.println("Hello, " + name + "!");
    }
}