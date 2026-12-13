import java.io.*;
import java.net.*;
import java.util.Scanner;

/*
 * TCP client that sends a number to Server and checks whether it is an Armstrong number.
 * Usage: java Client [server-host]
 */
public class Client {
    private static final int SERVER_PORT = 5002;

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        try (Scanner scanner = new Scanner(System.in);
             Socket socket = new Socket(host, SERVER_PORT);
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
             DataInputStream dis = new DataInputStream(socket.getInputStream())) {

            System.out.print("Enter a non-negative integer: ");
            String number = scanner.nextLine().trim();

            dos.writeUTF(number);
            System.out.println("Server: " + dis.readUTF());

        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
