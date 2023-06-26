package de.wethinkco.robotworlds;
import java.util.Scanner;
import java.util.ArrayList;

public class Input {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Enter your surname: ");
        String surname = scanner2.nextLine();

        ArrayList<String> personalDetails = new ArrayList<>(null);
        personalDetails.add(surname);
        personalDetails.add(name);
        System.out.println("Your personal details are: " + personalDetails);
        
       


    }

      
}
