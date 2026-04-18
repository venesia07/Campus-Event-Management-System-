/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package campus.event.management.system;
import java.util.*;

/**
 *
 * @author vswar
 */
public class CampusEventManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        EventManager manager = new EventManager();
        manager.loadEvents();
        
        System.out.println("Welcome to Richfield Campus Event Management System!");
        System.out.println("Select your role: ");
        System.out.println("1. Staff");
        System.out.println("2. Student");
        
        System.out.println();
        
        
        int role = input.nextInt();
        input.nextLine();
        
         
        if (role == 1){
            System.out.println("Enter your name: ");
            String name = input.nextLine();
            
            System.out.println("Enter your ID: ");
            int id = input.nextInt();
            input.nextLine();
            
            Staff staff = new Staff(name, id, manager);
                        
            int option;
            
            do {
                System.out.println("--- Staff Menu ---");
                System.out.println("1. Create Event");
                System.out.println("2. Update Event");
                System.out.println("3. Cancel Event");
                System.out.println("4. View Events");
                System.out.println("5. Search Events");
                System.out.println("6. View registered participants and waitlists");
                System.out.println("7. Exit");
                
                option = input.nextInt();
                input.nextLine(); 
                
                switch (option){
                    case 1 -> staff.createEvent();
                    case 2 -> staff.updateEvent();
                    case 3 -> staff.cancelEvent();
                    case 4 -> staff.viewEvents();
                    case 5 -> staff.searchEvent();
                    case 6 -> staff.allParticipantsAndWaitlist();
                    case 7 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid selection");
                }
                
            }
            
            while (option != 7);
        }
        
        else if (role == 2){
            System.out.println("Enter your name: ");
            String name = input.nextLine();
            
            System.out.println("Enter your ID: ");
            int id = input.nextInt();
            input.nextLine();
            
            Student student = new Student(name, id, manager);
            
            int option;
            
            do{
                System.out.println("--- Student Menu ---");
                System.out.println("1. Register For Event");
                System.out.println("2. Cancel Event Registration");
                System.out.println("3. Search Event");
                System.out.println("4. View Registration Status");
                System.out.println("5. Exit");
                
                option = input.nextInt();
                input.nextLine(); 
                
                switch (option){
                    case 1 -> student.registerForEvent();
                    case 2 -> student.cancelRegistration();
                    case 3 -> student.searchEvent();
                    case 4 -> student.viewRegistrationStatus();
                    case 5 -> {System.out.println("Exiting...");
                                return;
                            }                    
                    default -> System.out.println("Invalid selection");
                }
            }
            while(option != 5);
            
        }
        
        else{
            System.out.println("Invalid Role Selected");
        }
        
        manager.saveEvents(); 
               
        
    }
    
}
