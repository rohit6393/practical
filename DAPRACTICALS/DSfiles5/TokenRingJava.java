package com.mycompany.tokenring.java;

import java.util.Scanner;

public class TokenRingJava {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Nodes: ");
        int n = sc.nextInt();

        // Display Ring Structure
        System.out.println("Ring Structure is:");

        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }

        System.out.println("0");

        int ch;

        do {

            System.out.print("\nEnter Sender Node: ");
            int sender = sc.nextInt();

            System.out.print("Enter Receiver Node: ");
            int receiver = sc.nextInt();

            System.out.print("Enter Data: ");
            int data = sc.nextInt();

            // Token Passing
            System.out.print("Token Passing: ");

            for (int i = 0; i < sender; i++) {
                System.out.print(i + " -> ");
            }

            System.out.println(sender);

            // Sending Data
            System.out.println("Sender " + sender +
                    " sending data: " + data);

            // Forwarding Data
            for (int i = sender; i != receiver; i = (i + 1) % n) {

                System.out.println("Data forwarded by node " + i);
            }

            // Receiver
            System.out.println("Receiver " + receiver +
                    " received data: " + data);

            System.out.print("\nDo you want to continue? (1 = Yes / 0 = No): ");
            ch = sc.nextInt();

        } while (ch == 1);

        sc.close();
    }
}