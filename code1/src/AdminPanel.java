import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    List<RegisteredUsers> registeredUsers = new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    UserService u=new UserService();

    //显示所有选项
    public void userManagementOptions(){
        int number;
        while (true) {
        System.out.println("Welcome to E-Ryder Admininstrator Panel.\r\n" + 
                        "What do you want to do?\r\n" + 
                        "1.  Add New Users\r\n"+   
                        "2.  View Registered Users\r\n" + 
                        "3.  Remove Registered Users\r\n" + 
                        "4.  Update Registered Users\r\n" + 
                        "5.  Demo the Bike Rental System\r\n"+
                        "6.  EXIT");

        
        number=sc.nextInt();
       

       
            
        
        switch (number) {
            case 1:
                u.addNewUsers();
                break;
            case 2:
                u.viewRegisteredUsers();
                break;
            case 3:
                u.removeRegisteredUsers();
                break;
            case 4:
                u.updateRegisteredUsers();
                break;
            case 6:
                System.exit(0);
            case 5:
                RentalService bike=new RentalService();
                bike.simulateApplicationInput();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
                continue;
        }
    }
    }
   

    
}
