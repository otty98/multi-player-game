package de.wethinkco.robotworlds;// Java implementation of de.wethinkco.robotworlds.Server side
// It contains two classes : de.wethinkco.robotworlds.Server and de.wethinkco.robotworlds.ClientHandler
// Save file as de.wethinkco.robotworlds.Server.java

import de.wethinkco.robotworlds.protocol.requests.RequestMessage;
import de.wethinkco.robotworlds.protocol.helpers.JsonHelper;

import java.io.*;
import java.text.*;
import java.util.*;
import java.net.*;

// de.wethinkco.robotworlds.Server class
public class Server
{
    //a
    static List<Client> customers = new LinkedList<Client>();
    public static void main(String[] args) throws IOException
    {
        // server is listening on port 5056
        //new world object
        ServerSocket ss = new ServerSocket(1744);
        Thread commandListenerThread = new Thread(new CommandListener());
        commandListenerThread.start();

        // running infinite loop for getting
        // client request
        while (true)
        {
            Socket s = null;

            try
            {
                // socket object to receive incoming client requests
                s = ss.accept();

                System.out.println("A new client is connected : " + s);

                // obtaining input and out streams
                DataInputStream dis = new DataInputStream(s.getInputStream());
                DataOutputStream dos = new DataOutputStream(s.getOutputStream());

                System.out.println("Assigning new thread for this client");

                // create a new thread object
                Thread t = new ClientHandler(s, dis, dos);

                // Invoking the start() method
                t.start();

            }
            catch (Exception e){
                s.close();
                e.printStackTrace();
            }
        }
    }
    private static class CommandListener implements Runnable {

        @Override
        public void run() {
            System.out.println("enter command");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            while (true) {
                try {
                    String command = br.readLine();
                    if (command.equals("robots")) {

                        // Assuming you will have static list of customer. In which you will
                        // add a customer/client when a new client get connected and remove
                        // when a client get disconnected

                        System.out.println("Total Connected customer :" + Server.customers.size());
                        System.out.println("Details :");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

// de.wethinkco.robotworlds.ClientHandler class
class ClientHandler extends Thread
{
    DateFormat fordate = new SimpleDateFormat("yyyy/MM/dd");
    DateFormat fortime = new SimpleDateFormat("hh:mm:ss");
    final DataInputStream dis;
    final DataOutputStream dos;
    final Socket s;
    final JsonHelper jsonHelper;
    Robot robot;

    // Constructor
    public ClientHandler(Socket s, DataInputStream dis, DataOutputStream dos)
    {
        this.s = s;
        this.dis = dis;
        this.dos = dos;
        jsonHelper = new JsonHelper();
    }

    @Override
    public void run()
    {
        String received;
        String toreturn;
        try {
            dos.writeUTF("Welcome to Robot Worlds!");
            dos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // while (user hasn't launched)
        // make a new robot with the name
        // create a new method to handle the launch

        while (true)
        {
            try {

                // Ask user what he wants

                dos.writeUTF("Enter a command: ");

                // receive the answer from client
                received = dis.readUTF();
                RequestMessage receivedRequest = jsonHelper.JsonToRequestMessage(received);
                System.out.println(receivedRequest.getArguments());
                String rcvToSend = received;
                if(received.equals("exit"))
                {
                    System.out.println("de.wethinkco.robotworlds.Client " + this.s + " sends exit...");
                    System.out.println("Closing this connection.");
                    this.s.close();
                    System.out.println("Connection closed");
                    break;
                }

                // creating Date object
                Date date = new Date();

                // write on output stream based on the
                // answer from the client
                switch (received) {

                    case "forward":
                        toreturn = "moved forward";
                        dos.writeUTF(toreturn);
                        break;

                    case "back":
                        toreturn = "moved backward";
                        dos.writeUTF(toreturn);
                        break;

                    default:
                        String jsonResponse = jsonHelper.RequestMessageToJson(receivedRequest);
                        dos.writeUTF(jsonResponse);
                        break;
                }
            } catch (IOException e) {
                e.printStackTrace();
                break;
            }
        }

        try
        {
            // closing resources
            this.dis.close();
            this.dos.close();

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}


class JSONResponse{
    private String robot = "HAL";
    private List<User> user;

    public JSONResponse(List<User> user){
        this.user = user;
    }

    @Override
    public String toString(){
        return robot + " moved " + user.get(0).getName() + " " + user.get(0).getAge() + " steps";
    }

}
