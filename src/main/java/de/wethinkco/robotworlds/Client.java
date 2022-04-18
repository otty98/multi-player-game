package de.wethinkco.robotworlds;// Java implementation for a client
// Save file as de.wethinkco.robotworlds.Client.java

import com.google.gson.Gson;
import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.requests.*;

import javax.print.attribute.standard.ReferenceUriSchemesSupported;
import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Arrays;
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
            InetAddress ip = InetAddress.getByName("localhost");

            // establish the connection with server port 5056
            Socket s = new Socket(ip, 1744);

            // obtaining input and out streams
            DataInputStream dis = new DataInputStream(s.getInputStream());
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            System.out.println(dis.readUTF());
            // the following loop performs the exchange of
            // information between client and client handler
            Gson gson = new Gson();
            JsonHelper jsonHelper = new JsonHelper();
//            String serializedTest = new Gson().toJson(new test("Pranav", 21));




            while (true)
            {
                System.out.println(dis.readUTF());
                String tosend = scn.nextLine();
                RequestMessage request = createRequest("robot1", tosend);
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

    public static RequestMessage createRequest(String robot, String request){
        String[] splitCommands = request.split(" ");
        String command = splitCommands[0];

        List<Object> args = new ArrayList<>();

        if (splitCommands.length > 1) {
            args = getArgs(splitCommands);
        }

        switch (command) {
            case "turn":
                return new TurnRequestMessage(robot, args);
            case "forward":
                return new ForwardRequestMessage(robot, args);
            case "back":
                return new BackRequestMessage(robot, args);
            case "fire":
                return new FireRequestMessage(robot);
            case "look":
                return new LookRequestMessage(robot);
            case "reload":
                return new ReloadRequestMessage(robot);
            case "repair":
                return new RepairRequestMessage(robot);
            default:
                System.out.println("Invalid command.");
        }

        return null;
    }


    public static List<Object> getArgs(String[] splitCommand) {

        List<Object> args = new ArrayList<>();
        Object arg;

        for (int i = 1; i <= splitCommand.length-1; i++) {
            try {
                arg = Integer.parseInt(splitCommand[i]);
            } catch (NumberFormatException e) {
                arg = splitCommand[i];
            }
            args.add(arg);
        }

        return args;
    }

    public static boolean checkIfMovementArgs(List<Object> args) {
        return args.size() > 0;
    }
}

class User{
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class JSONRequest{
    private String robot = "HAL";
    private List<User> user;

    public JSONRequest(List<User> user){
        this.user = user;
    }
}


