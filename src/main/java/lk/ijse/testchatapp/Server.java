package lk.ijse.testchatapp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(3000);
            System.out.println("Server is Started");

            Socket socket = serverSocket.accept();

            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);

            while (true){
                String message = dataInputStream.readUTF();
                System.out.println("Message from Client: " +message);

                System.out.print("Enter message to send to the Client: ");
                String reply = scanner.nextLine();
                dataOutputStream.writeUTF(reply);
                dataOutputStream.flush();
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
