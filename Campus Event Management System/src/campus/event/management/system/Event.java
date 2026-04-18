
package campus.event.management.system;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private final int eventID;
    private String eventName;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private String eventLocation;
    private int eventMaxParticipants;
    
    ArrayList<String> registeredStudents = new ArrayList<>();
    ArrayList<String> eventWaitlist = new ArrayList<>();
    
    Event(int id, String name, LocalDate date, LocalTime time, String location, int maxParticipants){
        this.eventID = id;
        this.eventName = name;
        this.eventDate = date;
        this.eventTime = time;
        this.eventLocation = location;
        this.eventMaxParticipants = maxParticipants;
    }
    
    
    public int getID(){
        return this.eventID;
    }
    
    public void setName(String newName){
        this.eventName = newName;
    }
    public String getName(){
        return this.eventName;
    }
    
    public void setDate(LocalDate newDate){
        this.eventDate = newDate;
    }
    public LocalDate getDate(){
        return this.eventDate;
    }
    
    public void setTime(LocalTime newTime){
        this.eventTime = newTime;
    }
    public LocalTime getTime(){
        return this.eventTime;
    }
    
    public void setLocation(String newLocation){
        this.eventLocation = newLocation;
    }
    public String getLocation(){
        return this.eventLocation;
    }
    
    public void setMax(int newMax){
        this.eventMaxParticipants = newMax;
    }
    public int getMax(){
        return this.eventMaxParticipants;
    }
    
    
    
    public boolean availability(){
        if (registeredStudents.size() < eventMaxParticipants){
            return true;
        }
        else{
            return false;
        }
    }
    
    public void addStudentToRegistered(String studentID){
        registeredStudents.add(studentID);
    }
    
    public void cancelFromRegistered(String studentID){
        registeredStudents.remove(studentID);
    }
    
    public void addStudentToWaitlist(String studentID){
        eventWaitlist.add(studentID);
    }
    
    public void cancelFromWaitlist(String studentID){
        eventWaitlist.remove(studentID);
    }
    
    

    
    
    
    
    
}
