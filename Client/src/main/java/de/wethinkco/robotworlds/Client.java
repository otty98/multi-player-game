package de.wethinkco.robotworlds;// Java implementation for a client
// Save file as de.wethinkco.robotworlds.Client.java

import com.google.gson.Gson;
import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.requests.*;

import java.io.*;
import java.net.*;
import java.util.List;
import java.util.Scanner;

// de.wethinkco.robotworlds.Client class
public class Client
{
    String robot;

    public static void main(String[] args) throws IOException
    {
        try
        {
            Scanner scn = new Scanner(System.in);
            
            
            
            // getting localhost ip
            System.out.println("Enter IP: ");
            String ip = scn.nextLine();
            System.out.println("Enter Port: ");
            String port = scn.nextLine();

            while (!checkIpAndPort(ip, port)){
                System.out.println("Enter IP: ");
                ip = scn.nextLine();
                System.out.println("Enter Port: ");
                port = scn.nextLine();
            }

            // establish the connection with server port 5056
//            Socket s = new Socket(ip, Integer.parseInt(port));
            Socket s = new Socket(ip, Integer.parseInt(port));


            // obtaining input and out streams
            DataInputStream dis = new DataInputStream(s.getInputStream());
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            System.out.println(dis.readUTF());
            // the following loop performs the exchange of
            // information between client and client handler
            Gson gson = new Gson();
            JsonHelper jsonHelper = new JsonHelper();
//            String serializedTest = new Gson().toJson(new test("Pranav", 21));


            // keep looping until the user has launched

            // end loop when launched

            //(could create a new method inside of client that checks the command)

            while (true)
            {
                System.out.println(dis.readUTF());
                String tosend = scn.nextLine();
                RequestMessage request = RequestMessage.createRequest("robot1", tosend);
                String jsonReq = jsonHelper.RequestMessageToJson(request);
                dos.writeUTF(jsonReq);

                // If client sends exit,close this connection
                // and then break from the while loop
                if(tosend.equalsIgnoreCase("exit"))
                {
                    System.out.println("Closing this connection : " + s);
                    s.close();
                    System.out.println("Connection closed");
                    break;
                }

                // printing date or time as requested by client
                String received = dis.readUTF();
                System.out.println(received);
            }

            // closing resources
            scn.close();
            dis.close();
            dos.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    protected static boolean checkIpAndPort(String ip, String port){

        if (ip.contains(".")) {
            String[] splitIP = ip.split(".");
            if (splitIP.length == 4) {
                for (String s : splitIP) {
                    try {
                        Integer.parseInt(s);
                        if (-1 > Integer.parseInt(s) && Integer.parseInt(s) > 256) {
                            System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                                    "Ask the host for the correct IP.");
                            return false;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                                "Ask the host for the correct IP.");
                        return false;
                    }
                }
            }
        } else {
            System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                    "Ask the host for the correct IP.");
            return false;
        }

        try {
            if (port.length() == 0 || port.length() >= 5){
                System.out.println("Incorrect port length. Must be 0 < PORT < 5.");
                return false;
            }
        } catch (NumberFormatException ignored){
            System.out.println("Port must only contain numbers.");
            return false;
        }
        try {
            System.out.println("Attempting connecting... " +
                    "Please wait...");
            if (new Socket(ip, Integer.parseInt(port)).getInetAddress().isReachable(1)) {
                return true;
            }
        } catch (IOException e){
            System.out.println("Invalid connection. " +
                    "Please contact/ask the host for the correct IP and Port.");
            return false;
        }
        System.out.println("Invalid IP or Port. Ask the host for the correct details.");
        return false;
    }

}

