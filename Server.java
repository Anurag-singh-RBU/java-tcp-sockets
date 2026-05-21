import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{

    public void run() throws IOException{

        int PORT = 8080;  // Server will listen on this port

        ServerSocket ss = new ServerSocket(PORT);  // Created a server socket , now server will listen on this port for incoming client connections.
        ss.setSoTimeout(10000);  // If no client connects within 10 seconds , the server will stop waiting and throw a SocketTimeoutException.

        while(true){  // Server will keep running and waiting for client connections indefinitely until it is manually stopped or an exception occurs.

            try{

                System.out.println("Server is listening on port " + PORT);
                Socket s = ss.accept();  // The server will accept the connection request from the client and create a new socket for communication with that client. This method will wait until a client connects or the timeout is reached. 
                System.out.println("Connection accepted from client");

                PrintWriter toClient = new PrintWriter(s.getOutputStream() , true);  // This creates a PrintWriter object that allows the server to send data to the client through the output stream of the socket. The server can use this PrintWriter to write data that will be sent to the client.
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(s.getInputStream()));  // This creates a BufferedReader object that allows the server to read data sent by the client through the input stream of the socket. The server can use this BufferedReader to read data that the client sends.

                toClient.println("Hello from the server");  // The server sends a greeting message to the client using the PrintWriter.

                String message = fromClient.readLine();  // The server reads the message sent by the client using the BufferedReader. This will read a line of text sent by the client and store it in the variable "message".

                System.out.println("Message from client : " + message);

                toClient.close();  // Close the PrintWriter to free up resources
                fromClient.close();  // Close the BufferedReader to free up resources
                s.close();  // After the communication is done, the server closes the socket to free up resources and end the connection with the client.

            }

            catch(IOException e){

                e.printStackTrace();

            }
        }
    }

    public static void main(String[] args){

        Server server = new Server();  // Create an instance of the Server class

        try{

            server.run();  // Start the server to listen for client connections

        }

        catch(IOException e){

            e.printStackTrace();

        }

    }
    
}
