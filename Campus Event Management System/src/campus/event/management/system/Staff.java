/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campus.event.management.system;

/**
 *
 * @author vswar
 */
public class Staff extends Person{
    
    private EventManager staffMember;
    
    Staff(String name, int id, EventManager staffMember){
        super(name, id);
        this.staffMember = staffMember;        
    }
    
    public void createEvent(){
        staffMember.createEvent();
    }
    
    public void updateEvent(){
        staffMember.updateEvent();
    }
    
    public void cancelEvent(){
        staffMember.cancelEvent();
    }
    
    public void viewEvents(){
        staffMember.viewAllEvents();
    }
    
    public void searchEvent(){
        staffMember.searchMenu();
    }
    
    public void allParticipantsAndWaitlist(){
        staffMember.allParticipantsAndWaitlist();
    }
}
