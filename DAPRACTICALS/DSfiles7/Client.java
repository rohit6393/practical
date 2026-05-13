package webservice;

import java.util.Scanner;

public class Client {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Service s = new Service();

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        System.out.println("Addition = "
                + s.add(a, b));

        System.out.println("Subtraction = "
                + s.sub(a, b));

        System.out.println("Multiplication = "
                + s.mul(a, b));

        System.out.println("Division = "
                + s.div(a, b));
    }
}