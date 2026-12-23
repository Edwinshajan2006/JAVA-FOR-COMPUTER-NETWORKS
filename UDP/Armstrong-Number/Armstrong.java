import java.io.IOException;
import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/*
 * UDP client and server for checking Armstrong numbers.
 *
 * Server: java Armstrong server 2
 * Client: java Armstrong client [server-host]
 */
public class Armstrong {
    private static final int PORT = 5002;
    private static final int BUFFER_SIZE = 1024;

    private static boolean isArmstrong(String value) {
        if (!value.matches("\\d+")) {
            return false;
        }

        String numberText = new BigInteger(value).toString();
        BigInteger number = new BigInteger(numberText);
        int digits = numberText.length();
        BigInteger sum = BigInteger.ZERO;

        for (int i = 0; i < digits; i++) {
            int digit = numberText.charAt(i) - '0';
            sum = sum.add(BigInteger.valueOf(digit).pow(digits));
        }

        return sum.equals(number);
    }

    private static void runServer() {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Armstrong UDP server listening on port " + PORT);

            while (true) {
                byte[] buffer = new byte[BUFFER_SIZE];
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                String input = new String(
                    request.getData(), 0, request.getLength(), StandardCharsets.UTF_8
                ).trim();

                String response;
                if (!input.matches("\\d+")) {
                    response = "Invalid input. Enter a non-negative integer.";
                } else if (isArmstrong(input)) {
                    response = input + " is an Armstrong number.";
                } else {
                    response = input + " is not an Armstrong number.";
                }

                byte[] replyData = response.getBytes(StandardCharsets.UTF_8);
                DatagramPacket reply = new DatagramPacket(
                    replyData, replyData.length,
                    request.getAddress(), request.getPort()
                );
                socket.send(reply);

                System.out.println("Received: " + input);
                System.out.println("Sent: " + response);
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    private static void runClient(String host) {
        try (Scanner scanner = new Scanner(System.in);
             DatagramSocket socket = new DatagramSocket()) {

            socket.setSoTimeout(5000);
            InetAddress address = InetAddress.getByName(host);

            System.out.print("Enter a non-negative integer: ");
            String number = scanner.nextLine().trim();

            byte[] requestData = number.getBytes(StandardCharsets.UTF_8);
            DatagramPacket request = new DatagramPacket(
                requestData, requestData.length, address, PORT
            );
            socket.send(request);

            byte[] buffer = new byte[BUFFER_SIZE];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.receive(reply);

            String response = new String(
                reply.getData(), 0, reply.getLength(), StandardCharsets.UTF_8
            );
            System.out.println("Server: " + response);

        } catch (SocketTimeoutException e) {
            System.err.println("No response from server. Check that the server is running.");
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage:");
            System.out.println("  java Armstrong server");
            System.out.println("  java Armstrong client [server-host]");
            return;
        }

        if (args[0].equalsIgnoreCase("server")) {
            runServer();
        } else if (args[0].equalsIgnoreCase("client")) {
            String host = args.length > 1 ? args[1] : "localhost";
            runClient(host);
        } else {
            System.out.println("Invalid mode. Use 'server' or 'client'.");
        }
    }
}
