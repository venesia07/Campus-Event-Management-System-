/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campus.event.management.system;

/**
 *
 * @author vswar
 */
public class Student extends Person {    
    
    private EventManager studentUser;
    
    Student(String name, int id, EventManager studentUser){
        super(name, id);
        this.studentUser = studentUser;
    }
    
    public void registerForEvent(){
        studentUser.register();
    }
    
    public void cancelRegistration(){
        studentUser.cancelRegistration();
    }

    public void viewAvailableEvents(){
        studentUser.viewAllEvents();
    }
    
    public void viewRegistrationStatus(){
        studentUser.viewRegistrationStatus();
    }
    public void searchEvent(){
        studentUser.searchMenu();
    }
    
    
}
    
    
