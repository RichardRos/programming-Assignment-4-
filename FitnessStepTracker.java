//Richard Rosenthal
//50402854

//import Scanner
import java.util.Scanner;

//create class, main, Scanner
public class FitnessStepTracker {
    public static void main (String[] args){
        Scanner myScanner = new Scanner(System.in);



        System.out.println("Welcome to the Fitness Step Tracker!");
        System.out.println();

        System.out.print("Enter steps walked during this period (-1 to finish) : ");
        int steps = myScanner.nextInt();

        int totalSteps = 0;

        while (steps != -1) {
            totalSteps = totalSteps + steps;

            System.out.print("Enter steps walked during this period (-1 to finish) : ");
            steps = myScanner.nextInt();
        }

        System.out.println();
        System.out.println("Total steps walked today: " + totalSteps);

        if(totalSteps >= 10000){
            System.out.println("Great job! you reached your daily step goal.");
        }else {
            System.out.println("Keep moving! You are below the daily step goal.");
        }









    }//end main
}//end class