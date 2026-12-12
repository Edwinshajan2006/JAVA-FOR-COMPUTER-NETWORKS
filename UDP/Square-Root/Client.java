import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/*
 * UDP client that sends a number to Server and displays its square root.
 * Usage: java Client [server-host]
 */
public class Client {
    private static final int SERVER_PORT = 5001;
    private static final int BUFFER_SIZE = 1024;

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        try (Scanner scanner = new Scanner(System.in);
             DatagramSocket socket = new DatagramSocket()) {

            socket.setSoTimeout(5000);
            InetAddress address = InetAddress.getByName(host);

            System.out.print("Enter a non-negative number: ");
            String number = scanner.nextLine().trim();

            byte[] requestData = number.getBytes(StandardCharsets.UTF_8);
            DatagramPacket request = new DatagramPacket(
                requestData, requestData.length, address, SERVER_PORT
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
}
