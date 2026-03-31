import java.util.Scanner;

public class RentalService {
    private boolean isRegisteredUser;
    private String emailAddress;
    private String location;
    private String bikeID;
    private boolean locationValid;

    BikeService u=new BikeService();
    ActiveRental activeRental;

    Scanner sc=new Scanner(System.in);

    //模拟整个自行车租赁过程 
    public void simulateApplicationInput(){
        System.out.println("This is the simulation of the e-bike rental process.");
        System.out.println("State if the user is a registered user (true/false):");
        isRegisteredUser=sc.nextBoolean();
        sc.nextLine();
        System.out.println("Enter the email address of the user:");
        emailAddress=sc.nextLine();
        
        System.out.println("Enter the location of the bike:");
        location=sc.nextLine();
        

        System.out.println("\nSimulating the analysis of the rental request.");

        bikeID=u.analyseRequest(isRegisteredUser, emailAddress, location);

        if(!locationValid){
            return;
        }

        System.out.println("Simulating e-bike reservation…");

        u.reserveBike(bikeID);

        System.out.println("Displaying the active rentals…");

        u.viewActiveRentals();

        System.out.println("Simulating the end of the trip…");

        u.removeTrip(bikeID);

        System.out.println("Displaying the active rentals after trip end…");

        u.viewActiveRentals();

    }
    
}
