# TCP Armstrong Number

A simple Java TCP client-server program using `Socket`, `ServerSocket`,
`DataInputStream` and `DataOutputStream`.

The client sends a non-negative integer to the server. The server checks
whether it is an Armstrong number and sends the result back.

An Armstrong number is a number equal to the sum of each digit raised to
the power of the total number of digits. For example, `153 = 1³ + 5³ + 3³`.

## Run

Open a terminal in this folder and compile both files:

```bash
javac Server.java Client.java
```

Start the server first:

```bash
java Server
```

Open another terminal and run the client:

```bash
java Client
```

Enter a non-negative integer in the client terminal. To connect to a server
on another machine, pass its host name or IP address:

```bash
java Client 192.168.1.10
```

The server listens on TCP port `5002` and handles one client connection per run.
Run the server again for another client.
