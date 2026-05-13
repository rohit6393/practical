package clocksynchronization;

import java.io.*;
import java.net.*;
import java.time.LocalDateTime;

public class Client {

    public static void main(String[] args) {

        System.out.println("Client Started");

        try {

            Socket socket = new Socket("127.0.0.1", 4000);

            System.out.println("Connected To Server");

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            while (true) {

                String currentTime =
                        LocalDateTime.now().toString();

                dos.writeUTF(currentTime);

                System.out.println(
                        "Time Sent: " + currentTime
                );

                String response = dis.readUTF();

                System.out.println(response);

                Thread.sleep(1000);
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}