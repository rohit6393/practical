package rmi;

import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;

public class Server extends UnicastRemoteObject implements ServerIntf {

    Server() throws RemoteException {
        super();
    }

    public int addition(int a, int b) {
        return a + b;
    }

    public int substraction(int a, int b) {
        return a - b;
    }

    public int multiplication(int a, int b) {
        return a * b;
    }

    public float division(int a, int b) {
        return (float)a / b;
    }

    public int square(int a) {
        return a * a;
    }

    public double squareroot(int b) {
        return Math.sqrt(b);
    }

    public static void main(String args[]) {

        try {

            LocateRegistry.createRegistry(1099);

            Server s = new Server();

            Naming.rebind("rmi://localhost:1099/Server", s);

            System.out.println("Server Running...");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}