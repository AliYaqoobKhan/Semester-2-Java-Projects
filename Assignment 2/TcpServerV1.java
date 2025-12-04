import java.io.*;
import java.net.*;

class TcpServerV1 
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket serverSocket = new ServerSocket(9090);
        Socket clientSocket;

        DataInputStream inputFromClient;
        DataOutputStream outputToClient;

        String outgoingMessage;
        String incomingMessage;

        System.out.println("Waiting for client connection ...");

        clientSocket = serverSocket.accept();
        System.out.println("Client connected");

        inputFromClient = new DataInputStream(clientSocket.getInputStream());
        outputToClient = new DataOutputStream(clientSocket.getOutputStream());

        incomingMessage = inputFromClient.readUTF();
        System.out.println("Client Said: " + incomingMessage);

        outgoingMessage = "I have received your following message: \"" + incomingMessage + "\"";
        outputToClient.writeUTF(outgoingMessage);
        outputToClient.flush();

        inputFromClient.close();
        outputToClient.close();
        clientSocket.close();
        serverSocket.close();
    }
}
