//Richard Rosenthal
//50402854

//import Scanner
import java.util.Scanner;

//create class, main, and Scanner
public class CampusParkingAccessSystem {
    public static void main (String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter role (student/faculty/staff) : ");
        String role = myScanner.nextLine();

        System.out.print("Do you have a parking permit? (true/false) : ");
        boolean parkingPermit = myScanner.nextBoolean();

        System.out.print("Enter hour of the day (0-23) : ");
        int hourOfDay = myScanner.nextInt();

        if (role.equalsIgnoreCase("faculty") && parkingPermit) {
            System.out.println("Parking access granted.");
        }else if (role.equalsIgnoreCase("staff") && parkingPermit && hourOfDay > 6 && hourOfDay < 18) {
            System.out.println("Parking access granted.");
        }else if (role.equalsIgnoreCase("student") && parkingPermit && hourOfDay >= 18){
            System.out.println("Parking access granted");
        }else{
            System.out.println("Parking access denied.");
        }

        myScanner.close();



    }
}
