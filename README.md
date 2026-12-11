# Java for Computer Networks

<div align="center">

<img src="./profile-banner.svg" width="100%" alt="JAVA NETWORKING LAB project banner" />

</div>

<div align="center">

### Practical Java programs for TCP and UDP networking labs

[![Java](https://img.shields.io/badge/Language-Java-111827?style=flat-square&logo=openjdk)](https://www.java.com/)
[![Networking](https://img.shields.io/badge/Topic-Computer%20Networks-14532d?style=flat-square)](https://github.com/Edwinshajan2006/JAVA-FOR-COMPUTER-NETWORKS)

A collection of Java networking lab programs and practice exercises, organized by transport protocol and individual experiment.

</div>

## Repository structure

```text
JAVA-FOR-COMPUTER-NETWORKS/
├── TCP/
│   ├── File-Server/
│   ├── Library/
│   ├── Factorial/
│   ├── Matrix/
│   ├── Multi-User-Chat/
│   └── ... one folder per experiment
├── UDP/
│   ├── Abbreviation/
│   ├── Factorial/
│   ├── Prime/
│   ├── Remove-Spaces/
│   ├── Uppercase/
│   ├── Vowel-Counter/
│   └── Word-Count/
└── README.md
```

## TCP

Connection-oriented programs using Java `Socket`, `ServerSocket`, `DataInputStream` and `DataOutputStream`.

## UDP

Datagram programs using `DatagramSocket` and `DatagramPacket`.

## Running a program

1. Open the folder for the experiment.
2. For paired Java source files, compile them:

   ```bash
   javac Server.java Client.java
   ```

3. Start the server first:

   ```bash
   java Server
   ```

4. Open another terminal and run the client:

   ```bash
   java Client
   ```

Use the port and class names specified by each program. Some exercises remain in `.txt` files containing client and server examples; copy the relevant code into Java source files before compiling.

## Notes

- Each experiment is kept separate, not combined into a menu-driven program.
- Check the host address and port before running a client.
- Existing compiled `.class` files are retained; compile from source when possible.
- File names and capitalization matter on Linux.

---

<div align="center">

**Learn networking by building it.**

</div>


## Java socket programming quick reference

The following examples show the basic client-server structure for TCP and UDP. They use port `5000` and `localhost`, so run the server and client on the same machine for testing.

### TCP (Transmission Control Protocol)

TCP is connection-oriented. A client establishes a connection to the server, and data is exchanged through input and output streams.

**Important classes**

| Class | Purpose |
|---|---|
| `ServerSocket` | Listens for incoming client connections |
| `Socket` | Represents an established connection |
| `BufferedReader` | Reads text from an input stream |
| `PrintWriter` | Writes text to an output stream |

**TCP server — `TCPServer.java`**

```java
import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket socket = server.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );

        String message = in.readLine();
        System.out.println("Client: " + message);
        out.println("Message received by server!");

        socket.close();
        server.close();
    }
}
```

**TCP client — `TCPClient.java`**

```java
import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        out.println("Hello Server!");
        System.out.println("Server: " + in.readLine());

        socket.close();
    }
}
```

### UDP (User Datagram Protocol)

UDP is connectionless. Data is sent as independent datagrams using a socket. It does not guarantee delivery or ordering.

**Important classes**

| Class | Purpose |
|---|---|
| `DatagramSocket` | Sends and receives UDP datagrams |
| `DatagramPacket` | Holds the data and destination/source details |
| `InetAddress` | Represents an IP address |

**UDP server — `UDPServer.java`**

```java
import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[1024];

        DatagramPacket packet = new DatagramPacket(
            buffer, buffer.length
        );
        socket.receive(packet);

        String message = new String(
            packet.getData(), 0, packet.getLength()
        );
        System.out.println("Client: " + message);

        byte[] replyData = "Message received by server!".getBytes();
        DatagramPacket reply = new DatagramPacket(
            replyData,
            replyData.length,
            packet.getAddress(),
            packet.getPort()
        );
        socket.send(reply);

        socket.close();
    }
}
```

**UDP client — `UDPClient.java`**

```java
import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");

        byte[] data = "Hello Server!".getBytes();
        DatagramPacket packet = new DatagramPacket(
            data, data.length, address, 5000
        );
        socket.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket response = new DatagramPacket(
            buffer, buffer.length
        );
        socket.receive(response);

        String reply = new String(
            response.getData(), 0, response.getLength()
        );
        System.out.println("Server: " + reply);

        socket.close();
    }
}
```

### Compile and run the examples

Compile the client and server in the directory containing the source files:

```bash
javac TCPServer.java TCPClient.java
```

Start the server in the first terminal:

```bash
java TCPServer
```

Start the client in a second terminal:

```bash
java TCPClient
```

Repeat with `UDPServer.java` and `UDPClient.java` for the UDP example.

### TCP vs UDP

| Feature | TCP | UDP |
|---|---|---|
| Connection | Connection-oriented | Connectionless |
| Reliability | Reliable, ordered byte stream | No delivery or ordering guarantee |
| Data model | Stream | Datagrams |
| Java classes | `Socket`, `ServerSocket` | `DatagramSocket`, `DatagramPacket` |
| Typical use | File transfer, web connections | DNS, streaming, real-time traffic |

### Common networking ports

| Port | Common service |
|---:|---|
| 20, 21 | FTP |
| 22 | SSH |
| 23 | Telnet |
| 25 | SMTP |
| 53 | DNS |
| 80 | HTTP |
| 443 | HTTPS |

> **Note:** These are minimal learning examples. They handle one client/message and do not include production features such as validation, timeouts, concurrency, or robust exception handling. Use the port and host configured by each individual lab program.
