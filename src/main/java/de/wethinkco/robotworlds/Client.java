package de.wethinkco.robotworlds;// Java implementation for a client
// Save file as de.wethinkco.robotworlds.Client.java

import com.google.gson.Gson;

import java.io.*;
import java.net.*;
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
            Socket s = new Socket("10.200.109.209", 5056);

            // obtaining input and out streams
            DataInputStream dis = new DataInputStream(s.getInputStream());
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            System.out.println(dis.readUTF());
            // the following loop performs the exchange of
            // information between client and client handler

            String serializedTest = new Gson().toJson(new test("Pranav", 21));
            System.out.println(serializedTest);

            while (true)
            {
                System.out.println(dis.readUTF());
                String tosend = scn.nextLine();
                dos.writeUTF(tosend);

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

class test{
    public String name;
    public int age;

    public test(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
