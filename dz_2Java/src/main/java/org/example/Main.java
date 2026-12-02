package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Enter width ");
        int width = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter length ");
        int length = Integer.parseInt(scanner.nextLine());

        if (length < 0 || width < 0) {
            System.out.println("Error: length and width cannot be negative.");
            return;
        }

        int p = (length + width) * 2;
        int s = length * width;

        System.out.println("Your p: " + p);
        System.out.println("Your s: " + s);

        scanner.close();

    }

}
