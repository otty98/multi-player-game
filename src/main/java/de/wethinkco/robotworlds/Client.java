package de.wethinkco.robotworlds;// Java implementation for a client
// Save file as de.wethinkco.robotworlds.Client.java

import com.google.gson.Gson;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

// de.wethinkco.robotworlds.Client class
public class Client
{
    public static void main(String[] args) throws IOException
    {
        try
        {
            Scanner scn = new Scanner(System.in);

            // getting localhost ip
            InetAddress ip = InetAddress.getByName("localhost");

            // establish the connection with server port 5056
            Socket s = new Socket("192.168.232.131", 1744);

            // obtaining input and out streams
            DataInputStream dis = new DataInputStream(s.getInputStream());
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            System.out.println(dis.readUTF());
            // the following loop performs the exchange of
            // information between client and client handler
            Gson gson = new Gson();

//            String serializedTest = new Gson().toJson(new test("Pranav", 21));




            while (true)
            {
                System.out.println(dis.readUTF());
                String tosend = scn.nextLine();
                User user = new User(tosend, 21);
                String jsonReq = gson.toJson(new JSONRequest(List.of(user)));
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

class checkRequest{
    // This will check what request needs to be made based on the commands that the user enters.
    // Variable inside of the while loop above will be of RequestMessage type.
    // whatever function returns the check
}