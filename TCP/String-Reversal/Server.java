import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        DataInputStream dis =
            new DataInputStream(s.getInputStream());

        DataOutputStream dos =
            new DataOutputStream(s.getOutputStream());

        String str = dis.readUTF();

        String reverse = new StringBuilder(str).reverse().toString();

        dos.writeUTF(reverse);

        System.out.println("Received : " + str);
        System.out.println("Sent : " + reverse);

        s.close();
        ss.close();
    }
}
