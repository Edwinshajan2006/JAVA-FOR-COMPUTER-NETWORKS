import java.io.*;
import java.math.BigInteger;
import java.net.*;

/*
 * TCP server that checks whether a received number is an Armstrong number.
 * An Armstrong number is equal to the sum of its digits raised to the
 * power of the number of digits.
 */
public class Server {
    private static final int SERVER_PORT = 5002;

    private static boolean isArmstrong(String value) {
        if (!value.matches("\\d+")) {
            return false;
        }

        BigInteger number = new BigInteger(value);
        int digits = value.length();
        BigInteger sum = BigInteger.ZERO;

        for (int i = 0; i < value.length(); i++) {
            int digit = value.charAt(i) - '0';
            sum = sum.add(BigInteger.valueOf(digit).pow(digits));
        }

        return sum.equals(number);
    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT)) {
            System.out.println("Server started. Waiting for client...");

            try (Socket socket = serverSocket.accept();
                 DataInputStream dis = new DataInputStream(socket.getInputStream());
                 DataOutputStream dos = new DataOutputStream(socket.getOutputStream())) {

                System.out.println("Client connected.");
                String number = dis.readUTF().trim();

                if (!number.matches("\\d+")) {
                    dos.writeUTF("Invalid input. Enter a non-negative integer.");
                } else if (isArmstrong(number)) {
                    dos.writeUTF(number + " is an Armstrong number.");
                } else {
                    dos.writeUTF(number + " is not an Armstrong number.");
                }

                System.out.println("Received: " + number);
            }

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
