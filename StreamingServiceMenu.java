//Richard Rosenthal
//50402854

// import Scanner
import java.util.Scanner;

//create class, main, and Scanner
public class StreamingServiceMenu {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Welcome to the Streaming Service!");
        System.out.println();

        System.out.println("Streaming Service Menu");
        System.out.println("1 - Movies");
        System.out.println("2 - TV Shows");
        System.out.println("3 - Documentaries");
        System.out.println("4 - Kids");
        System.out.println("5 - Exit");
        System.out.println();

        System.out.print("Enter your choice: ");
        int choice = myScanner.nextInt();
        System.out.println();

        switch (choice) {
            case 1:
                System.out.println("Recommended Movie: Interstellar");
                break;
            case 2:
                System.out.println("Recommended TV Show: Stranger Things");
                break;
            case 3:
                System.out.println("Recommended Documentary: Planet Earth");
                break;
            case 4:
                System.out.println("Recommended Kids Show: Hello Ninja");
                break;
            case 5:
                System.out.println("Exiting program. Enjoy your day!");
                break;
            default: System.out.println("Invalid selection. Please enter a number between 1 and 5.");
        }

        myScanner.close();





    }//end main
}//end class
