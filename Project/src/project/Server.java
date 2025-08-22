package project;
import java.io.*;
import java.net.*;


public class Server {
    public static void main(String[] args) throws IOException {
        ClientSide c = new ClientSide();
        c.show();
        ServerSocket serverSocket = new ServerSocket(1234); // Listen on port 1234
        System.out.println("Server is running...");

        while (true) {
            Socket socket = serverSocket.accept(); // Accept a connection
            System.out.println("Client connected");
            // Create a new thread for each client
            new Thread(new ClientHandler(socket)).start();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Receive username and password
            String username = in.readLine();
            String password = in.readLine();

           if (!("abdullah eid elsayed ammar".equals(username))){
                out.println("Wrong username");
            } else if(!("sec2_33243040".equals(password))){
                out.println("Wrong Password");
            }else {
                out.println("Login successful");
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
