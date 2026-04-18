/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campus.event.management.system;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;

/**
 *
 * @author vswar
 */
public class EventManager {
    
    ArrayList<Event> allEvents = new ArrayList<>();
    Scanner input = new Scanner(System.in);
    
    public int validateInt(String outputMessage){
        while (true){
            System.out.println(outputMessage);
            if (input.hasNextInt()){
                int number = input.nextInt();
                input.nextLine();
                return number;
            }
            else{
                System.out.println("Invalid number. Please try again: ");
                input.nextLine();
            }
        }
    }
    
    public String validateString(String outputMessage){
        while (true){
            System.out.println(outputMessage);
            String text = input.nextLine();
            if (!text.trim().isEmpty()){
                return text;               
            }
            else{
                System.out.println("Event name required. Please enter event name: ");
            }
        }
    }
    
    public LocalDate validateDate(String outputMessage){
        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        while(true){
            System.out.println(outputMessage);
            String date = input.nextLine();
            
            if(date.matches("\\d{2}/\\d{2}/\\d{4}")){
                String[] dateParts = date.split("/");
                int day = Integer.parseInt(dateParts[0]);
                int month = Integer.parseInt(dateParts[1]);
                int year = Integer.parseInt(dateParts[2]);
                
                if (month >= 01 && month <= 12 && day >= 1 && day <= 31){
                    LocalDate validDate = LocalDate.parse(date, formatDate);
                    return validDate;
                }
                else{
                    System.out.println("Invalid day or month entered");
                } 
                
            }
            
            else{
                System.out.println("Invalid format. Please enter date (dd/MM/yyyy)");
            }
        }       
    }
    
    public LocalTime validateTime(String outputMessage){
        DateTimeFormatter formatTime = DateTimeFormatter.ofPattern("HH:mm");
        
        while(true){
            System.out.println(outputMessage);
            String time = input.nextLine();
            
            if(time.matches("\\d{2}:\\d{2}")){
                String[] dateParts = time.split(":");
                int hour = Integer.parseInt(dateParts[0]);
                int minute= Integer.parseInt(dateParts[1]);                
                
                if (hour >= 00 && hour <= 23 && minute >= 00 && minute <= 59){
                    LocalTime validTime = LocalTime.parse(time, formatTime);
                    return validTime;
                }
                else{
                    System.out.println("Invalid hour or minute entered");
                } 
                
            }
            
            else{
                System.out.println("Invalid format. Please enter time (HH:mm)");
            }
        }       
    }
    
    
    
    public void createEvent(){
        System.out.println();
        System.out.println("Event Creation: ");
        System.out.println();
        
        int id; 
        
        while (true){
            id = validateInt("EventID: ");                
            boolean eventAlreadyExists = false;

            for (Event event : allEvents){                    
                if (id == event.getID()){
                    eventAlreadyExists = true;
                    break; 
                }                
            }

            if (eventAlreadyExists){
                System.out.println("Event with ID " + id + " already exists. Please try again.");
            }
            else{
                break;
            }                
        }
        
         String name = validateString("Event Name: ");
         LocalDate date = validateDate("Event Date: ");
         LocalTime time= validateTime("Event Time: ");
         String location = validateString("Event Location: ");
         int maxParticipants;
         while (true){
             maxParticipants= validateInt("Maximum Participants: ");
            if (maxParticipants > 0){
                break;
            }
            else{
                System.out.println("Invalid number of maximum participants. Please try again");
            }
         }
         Event eventCreated = new Event(id, name, date, time, location, maxParticipants);
         allEvents.add(eventCreated);

         System.out.println("Event successfully created!"); 
         saveEvents();
     }
      
    
    public void viewAllEvents(){
        System.out.println();
        System.out.println("Campus Events:");
        
        if (allEvents.isEmpty()){
            System.out.println("No events have been created");
            return;
        }
        
        int sortBy = validateInt("Sort by: 1. Event Name | 2. Event Date");
        
        if (sortBy != 1 && sortBy != 2){
            System.out.println("Invalid option selected");
            return;
        }
               
        if (sortBy == 1){
             Collections.sort(allEvents, new Comparator<Event>(){                 
                     public int compare(Event event1, Event event2){
                     return event1.getName().compareToIgnoreCase(event2.getName());
                     };
                     
             });
        }
        
        if (sortBy == 2){
            Collections.sort(allEvents, new Comparator<Event>(){   
                 
                     public int compare(Event event1, Event event2){
                         DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
                         return event1.getDate().compareTo(event2.getDate());
                     };
                     
             });
        }
        for (Event event : allEvents){
            System.out.println("EventID: " + event.getID() + " | " +
                               "EventName: " + event.getName() + " | " +
                               "EventDate: " + event.getDate() + " | " + 
                               "EventTime: " + event.getTime() + " | " + 
                               "EventLocation: " + event.getLocation() + " | " +
                               "MaximumPerticipants: " + event.getMax() + " | " +
                               "Registered Students: " + event.registeredStudents.size() + " | " +
                               "Waitlisted Students: " + event.eventWaitlist.size()           
                    );
        }
    }
    
    public Event findEvent(int findID){ 
        for (Event event : allEvents){
            if (event.getID() == findID){
                return event;
            }
        }
        
        return null;
    }
    
    
    public void register(){        
        System.out.println("Event Registration:");
        
        int findID = validateInt("Enter EventID: ");   
        String studentid = validateString("Enter studentID: ");
        
        Event event = findEvent(findID);
        
        if (event == null){
            System.out.println("Event not found. Registration unsuccessful");
            return;
        }
        
        if (event.registeredStudents.contains(studentid)){
            System.out.println("You have already registered. ");
            return;
        }
        
        if (event.eventWaitlist.contains(studentid)){
            System.out.println("You are already waitlisted. ");
            return;
        }
        
        if (event.availability()){
            event.addStudentToRegistered(studentid);
            System.out.println("You have successfully registered for event");
        }
        
        else {
            event.addStudentToWaitlist(studentid);
            System.out.println("You have been added to the waitlist of event");
        }
        
        saveEvents();
    }
    
    public void cancelRegistration(){
        System.out.print("Registration Cancellation:");        
        
        String studentID = validateString("Enter studentID: ");
        int findID = validateInt("Enter eventID: ");
        
        Event event = findEvent(findID);
        
        if (event == null){
            System.out.println("Event not found");
            return;
        }
        
        if (event.registeredStudents.contains(studentID)){
            event.registeredStudents.remove(studentID);
            System.out.println("Registration cancelled");
            
            if (!event.eventWaitlist.isEmpty()){
                String studentToPromote = event.eventWaitlist.get(0);
                event.registeredStudents.add(studentToPromote);   
                event.eventWaitlist.remove(studentID);
                System.out.println("Student " + studentToPromote + " has been promoted from the witlist to the event.");
            }
        }
        
        else if (event.eventWaitlist.contains(studentID)){
            event.eventWaitlist.remove(studentID);
            System.out.println("Waitlist Registration Cancelled");
           
        }
        
        else{
            System.out.println("Registration not found");
        }
        
        saveEvents();
    }
    
    public void viewRegistrationStatus(){
        
        System.out.println("Enter studentID: ");        
        String studentID = input.nextLine();   
        
        boolean studentFound = false;
        
        for (Event event : allEvents){           
            if (event.registeredStudents.contains(studentID)){
                studentFound = true;
                System.out.println("You are registered for " + event.getName());
            }
            
            else if(event.eventWaitlist.contains(studentID)){
                System.out.println("You have been added to the waiting list for "+ event.getName());
                studentFound = true;
            }            
        }
        if (studentFound == false){
            System.out.println("You are not registered or waitlisted for any events");
        }
        
        
    }
    
    public void cancelEvent(){
        System.out.println("Cancel Event");
        
        int findID = validateInt("Enter eventID: ");         
                      
        Event event = findEvent(findID);
        
        if (event == null){
            System.out.println("Event not found");
            return;
        }
        else{        
            allEvents.remove(event);
            System.out.println("Event " + findID + " successfully cancelled");
        }       
        saveEvents();
        
    }
    
    public void updateEvent(){
        System.out.println("Update Event: ");
        
        
        int findID = validateInt("Enter eventID: ");        
        
        Event event = findEvent(findID);
        
        if (event == null){
            System.out.println("Event not found");
            return;            
        }
        else{
            System.out.println("Enter new event name (leave blank if no new name):");            
            String newName = input.nextLine();
            if (!newName.isEmpty()){
                event.setName(newName);
            }
                        
            System.out.println("Enter new event time (leave blank if no new time): ");
            String time = input.nextLine();
            if (!time.isEmpty()){
                LocalTime newTime = LocalTime.parse(time, java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
                event.setTime(newTime);
            }
            
            System.out.println("Enter event new location: (leave blank if no new location)");
            String newLocation = input.nextLine();
            if (!newLocation.isEmpty()){
                event.setLocation(newLocation);
            }
        }
        System.out.println("Event successfully updated");
        saveEvents();
    }
    
    
    public Event searchEvents(LocalDate eventDate){
        for (Event event : allEvents){
            if (event.getDate().equals(eventDate)){
                return event;
            }
        }
        return null;
    }
    
    public Event searchEvents(String eventName){
        for (Event event : allEvents){
            if (event.getName().equalsIgnoreCase(eventName)){
                return event;
            }
        }
        return null;
    }
    
    public void searchMenu(){
        System.out.println("Search Event");
        
        int searchChoice = validateInt("Search by 1) Name 2) Date");
        
        Event event = null;
        
        if (searchChoice != 1 && searchChoice != 2){
            System.out.println("Invalid Selection.");            
        }
        
        if (searchChoice == 1){
            String name = validateString("Enter eventName: ");
            event = searchEvents(name);
        }
        else if (searchChoice == 2){
            LocalDate date = validateDate("Enter eventDate: ");
            event = searchEvents(date);
        }
        else{
            System.out.println("Invalid selection");
            return;
        }
        
        if (event != null){
            System.out.println("EventID: " + event.getID() + " | " +
                               "EventName: " + event.getName() + " | " +
                               "EventDate: " + event.getDate() + " | " + 
                               "EventTime: " + event.getTime() + " | " + 
                               "EventLocation: " + event.getLocation() + " | " +
                               "MaximumPerticipants: " + event.getMax() + " | " +
                               "Registered Students: " + event.registeredStudents.size() + " | " +
                               "Waitlisted Students: " + event.eventWaitlist.size()           
                    );
        }
        else{
            System.out.println("No event found");
        }  
    }
    
    public void allParticipantsAndWaitlist(){        
        int id = validateInt("Enter eventID to view: ");        
        
        Event eventFound = findEvent(id);
       
        if (eventFound == null){
            System.out.println("Event not found");
            return;            
        }
        
        System.out.println("Registered Students: ");
        
        if (eventFound.registeredStudents.isEmpty()){
            System.out.println("No students registered for this event");
        }
        else{
            for (String reg : eventFound.registeredStudents){
                System.out.println(reg);
            }
        }
        
        System.out.println("Waitlisted Students: ");
        
        if (eventFound.eventWaitlist.isEmpty()){
            System.out.println("No students have been waitlisted for this event");
        }
        else{
            for (String wait : eventFound.eventWaitlist){
                System.out.println(wait);
            }
        }
    }
    
   
   public void saveEvents(){
       FileWriter writer = null; 
       
       
       try{
           writer = new FileWriter("AllEvents.txt");       
            for (Event event : allEvents){
                
                String regStudents;
                if (event.registeredStudents.isEmpty()){
                    regStudents = "";
                }
                else{
                    regStudents = String.join(", ", event.registeredStudents);
                }
                
                String waitlistStudents;
                if (event.eventWaitlist.isEmpty()){
                    waitlistStudents = "";
                }
                else{
                    waitlistStudents = String.join(", ", event.eventWaitlist);
                }
                
                writer.write(
                        event.getID() + "|" +
                        event.getName() + "|" + 
                        event.getDate() + "|" +
                        event.getTime() + "|" +
                        event.getLocation() + "|" +
                        event.getMax() + "|" +
                        regStudents + "|" +
                        waitlistStudents + "\n"

                );
            }
            System.out.println("Events successfully saved");
       writer.close();           
       }      
       catch (IOException exc){
           System.out.println("Error occured in saving events to file");
       }
   }
   
   public void loadEvents () {
       File file = new File("AllEvents.txt");
       
       if (!file.exists()){
           System.out.println("No saved events found. System starting with no events");
           return;
       }
       
       Scanner fileReader = null; 
       
       try{
           fileReader = new Scanner(file);
            allEvents.clear();

            while(fileReader.hasNextLine()){
                String line = fileReader.nextLine();
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                LocalDate date = LocalDate.parse(parts[2]);
                LocalTime time = LocalTime.parse(parts[3]);
                String location = parts[4];
                int max = Integer.parseInt(parts[5]);

                Event event = new Event(id, name, date, time, location, max);

                if (parts.length > 6 && !parts[6].isEmpty() && !parts[6].equals("0")){
                    String[] regs = parts[6].split(", ");
                    for (String reg : regs){
                        if (!reg.isEmpty()){
                            event.registeredStudents.add(reg);
                        }
                    }
                }

                if (parts.length > 7 && !parts[7].isEmpty() && !parts.equals("0")){
                    String[] waits = parts[7].split(", ");
                    for (String wait : waits){
                        if (!wait.isEmpty()){
                            event.eventWaitlist.add(wait);
                        }
                    }
                }

                allEvents.add(event);           
            }
            
            fileReader.close();
            System.out.println("Events loaded");
            
        } 
       
       catch(FileNotFoundException fileExc){
       System.out.println("File containing events not found");
       
       }   
    }
   
   
   
   
}