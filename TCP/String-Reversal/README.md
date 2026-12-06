# TCP String Reversal

A simple TCP client-server program using Java `Socket`, `ServerSocket`, `DataInputStream` and `DataOutputStream`.

The client sends a string to the server. The server reverses it and sends the result back.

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

Enter a string in the client terminal to receive its reversed form.

The server handles one client connection per run. Run the server again for another client.
