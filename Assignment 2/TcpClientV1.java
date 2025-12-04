import java.io.*;
import java.net.*;

class TcpClientV1
{
    public static void main(String[] args) throws Exception
    {
        Socket clientSocket = new Socket("localhost", 9090);
        DataInputStream inputFromServer = new DataInputStream(clientSocket.getInputStream());
        DataOutputStream outputToServer = new DataOutputStream(clientSocket.getOutputStream());
        BufferedReader userInputReader = new BufferedReader(new InputStreamReader(System.in));

        String serverResponse = "";
        String userMessage = "";

        System.out.print("Write your message for the server: ");
        userMessage = userInputReader.readLine();

        outputToServer.writeUTF(userMessage);
        outputToServer.flush();

        serverResponse = inputFromServer.readUTF();
        System.out.println("Response from Server is: " + serverResponse);

        userInputReader.close();
        outputToServer.close();
        inputFromServer.close();
        clientSocket.close();
    }
}
