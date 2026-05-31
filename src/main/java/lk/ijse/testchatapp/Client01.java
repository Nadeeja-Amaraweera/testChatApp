package lk.ijse.testchatapp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client01 {
    public static void main(String[] args) {
        try {

            Socket remoteSocket = new Socket("127.0.0.1",3000);
            System.out.println("Client Started");

            DataInputStream dataInputStream = new DataInputStream(remoteSocket.getInputStream());
            DataOutputStream dataOutputStream = new DataOutputStream(remoteSocket.getOutputStream());

            Scanner scanner = new Scanner(System.in);

            while (true){
                System.out.print("Enter a message to send to the Server: ");
                String message = scanner.nextLine();
                dataOutputStream.writeUTF(message);
                dataOutputStream.flush();

                String serverReply = dataInputStream.readUTF();
                System.out.println("Message from Server: " + serverReply);
            }

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
