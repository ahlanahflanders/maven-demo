package com.example;
import org.apache.commons.lang3.StringUtils;

public class App {
    public static void main(String[] args) {
        // Demonstrate using Apache Commons Lang
        String message = "hello, maven!";
        System.out.println(StringUtils.capitalize(message));

        // Demonstrate your own Java logic: factorial
        int n = 5;
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + n + " is " + factorial);
    }
}