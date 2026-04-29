//Richard Rosenthal
//50402854

//import scanner
import java.util.Scanner;

//create class, main, Scanner
public class CampusParkingAccessSystemBonus {
    public static void main (String[] args){
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter role (student/faculty/staff) : ");
        String role = myScanner.nextLine();

        System.out.print("Do you have a parking permit? (true/false) : ");
        boolean parkingPermit = myScanner.nextBoolean();

        System.out.print("Enter hour of the day (0-23) : ");
        int hourOfDay = myScanner.nextInt();

        boolean accessGranted = false;

        if (role.equalsIgnoreCase("faculty") && parkingPermit) {
            accessGranted = true;
        }else if (role.equalsIgnoreCase("staff") && parkingPermit && hourOfDay > 6 && hourOfDay < 18) {
            accessGranted = true;
        }else if (role.equalsIgnoreCase("student") && parkingPermit && hourOfDay >= 18) {
            accessGranted = true;
        }
        if (accessGranted){
            System.out.println("Parking access granted");
        }else {
            System.out.println("Parking access denied.");
        }


    }//end main
}//end class