import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client{

    public void run() throws IOException , UnknownHostException{

        int PORT = 8080;  // The port number that the client will connect to on the server
        InetAddress address = InetAddress.getByName("localhost");  // The IP address of the server to which the client will connect. In this case, it is set to "localhost", which means the client will connect to a server running on the same machine.

        Socket s = new Socket(address , PORT);  // The client creates a socket and connects to the server at the specified address and port. This will establish a connection between the client and the server.

        PrintWriter toServer = new PrintWriter(s.getOutputStream() , true);  // This creates a PrintWriter object that allows the client to send data to the server through the output stream of the socket. The client can use this PrintWriter to write data that will be sent to the server.
        
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(s.getInputStream()));  // This creates a BufferedReader object that allows the client to read data sent by the server through the input stream of the socket. The client can use this BufferedReader to read data that the server sends.

        toServer.println("Hello from the client");  // The client sends a greeting message to the server using the PrintWriter.
        String response = fromServer.readLine();  // The client reads the response from the server using the BufferedReader. This will read a line of text sent by the server and store it in the variable "response".
        System.out.println("Response from server : " + response);

        toServer.close();  // Close the PrintWriter to free up resources
        fromServer.close();  // Close the BufferedReader to free up resources
        s.close();  // After the communication is done, the client closes the socket to free up resources and end the connection with the server.

    }

    public static void main(String[] args){

        Client client = new Client();  // Create an instance of the Client class

        try{

            client.run();  // Start the client to connect to the server and communicate

        }

        catch(IOException e){

            e.printStackTrace();

        }

    }
   
}
