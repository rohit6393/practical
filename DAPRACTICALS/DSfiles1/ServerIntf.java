package rmi;

import java.rmi.*;

public interface ServerIntf extends Remote {

    int addition(int a, int b) throws RemoteException;

    int substraction(int a, int b) throws RemoteException;

    int multiplication(int a, int b) throws RemoteException;

    float division(int a, int b) throws RemoteException;

    int square(int a) throws RemoteException;

    double squareroot(int b) throws RemoteException;
}