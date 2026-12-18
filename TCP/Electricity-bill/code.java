
import java.net.*;
import java.io.*;

class Server {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting...");

        Socket s = ss.accept();

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        int units = dis.readInt();
        double amount;

        if (units <= 100)
            amount = units * 10;
        else if (units <= 200)
            amount = 100 * 10 + (units - 100) * 20;
        else
            amount = 100 * 10 + 100 * 20 + (units - 200) * 30;

        dos.writeDouble(amount);

        System.out.println("Units consumed: " + units);
        System.out.println("Bill amount: Rs. " + amount);

        s.close();
        ss.close();
    }
}










import java.net.*;
import java.io.*;
import java.util.Scanner;

class Client {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("localhost", 5000);

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of units consumed: ");
        int units = sc.nextInt();

        dos.writeInt(units);

        double amount = dis.readDouble();

        System.out.println("Electricity Bill: Rs. " + amount);

        s.close();
    }
}
