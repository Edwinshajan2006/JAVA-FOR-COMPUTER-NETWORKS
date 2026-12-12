import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

/*
 * UDP server that receives a number and returns its square root.
 * Run the server before starting SquareRootClient.
 */
public class Server {
    private static final int PORT = 5001;
    private static final int BUFFER_SIZE = 1024;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Square root UDP server listening on port " + PORT);

            while (true) {
                byte[] buffer = new byte[BUFFER_SIZE];
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                String input = new String(
                    request.getData(), 0, request.getLength(), StandardCharsets.UTF_8
                ).trim();

                String response;
                try {
                    double number = Double.parseDouble(input);

                    if (!Double.isFinite(number) || number < 0) {
                        response = "Error: enter a finite, non-negative number.";
                    } else {
                        response = "Square root of " + number + " = " + Math.sqrt(number);
                    }
                } catch (NumberFormatException e) {
                    response = "Error: invalid number. Please send a numeric value.";
                }

                byte[] replyData = response.getBytes(StandardCharsets.UTF_8);
                DatagramPacket reply = new DatagramPacket(
                    replyData,
                    replyData.length,
                    request.getAddress(),
                    request.getPort()
                );
                socket.send(reply);

                System.out.println("Client " + request.getAddress()
                    + ":" + request.getPort() + " -> " + input);
                System.out.println("Sent: " + response);
            }
        } catch (SocketException e) {
            System.err.println("Could not open UDP port " + PORT + ": " + e.getMessage());
        } catch (IOException e) {
            System.err.println("UDP communication error: " + e.getMessage());
        }
    }
}
