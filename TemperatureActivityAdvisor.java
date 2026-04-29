// Richard Rosenthal
//50402854

//import scanner
import java.util.Scanner;

//create class, main, Scanner

public class TemperatureActivityAdvisor {
    public static void main (String [] args){
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Welcome to the Temperature Activity Advisor!");
        System.out.println();
        System.out.print("Enter the temperature in F: ");
        double temperature = myScanner.nextDouble();
        System.out.println();

        if (temperature >= 90){
            System.out.println("It is very hot outside. Stay hydrated and consider indoor activities.");
        }else if (temperature >= 75){
            System.out.println("Great weather for outdoor sports or a walk.");
        }else if(temperature >= 60) {
            System.out.println("Nice and mild. Perfect for jogging or biking.");
        } else if(temperature >= 40){
            System.out.print("It is cool outside. You may want a light jacket");
        }else{
            System.out.println("It is cool outside. Stay warm!");
        }

        myScanner.close();


    }//end main
}//end class