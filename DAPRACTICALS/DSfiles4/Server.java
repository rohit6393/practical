package clocksynchronization;

import java.io.*;
import java.net.*;
import java.time.LocalDateTime;
import java.util.*;

public class Server {

    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) {
        
        System.out.println("Program Running");

        try {

            ServerSocket serverSocket = new ServerSocket(4000);

            System.out.println("Server Started...");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("Client Connected: " + socket);

                DataInputStream dis =
                        new DataInputStream(socket.getInputStream());

                DataOutputStream dos =
                        new DataOutputStream(socket.getOutputStream());

                ClientHandler client =
                        new ClientHandler(socket, dis, dos);

                Thread t = new Thread(client);

                clients.add(client);

                t.start();
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}

class ClientHandler implements Runnable {

    Socket socket;
    DataInputStream dis;
    DataOutputStream dos;

    public ClientHandler(Socket socket,
                         DataInputStream dis,
                         DataOutputStream dos) {

        this.socket = socket;
        this.dis = dis;
        this.dos = dos;
    }

    @Override
    public void run() {

        while (true) {

            try {

                String clientTime = dis.readUTF();

                System.out.println("Client Time: " + clientTime);

                String serverTime =
                        LocalDateTime.now().toString();

                dos.writeUTF(
                        "Synchronized Time: " + serverTime
                );

                Thread.sleep(1000);

            } catch (Exception e) {

                System.out.println(e);
                break;
            }
        }

        try {

            dis.close();
            dos.close();
            socket.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}