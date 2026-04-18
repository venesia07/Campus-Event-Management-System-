Campus Event Management System

Project Description
The campus event management system is a Java-based console application, designed to allow staff members and students manage campus events efficiently. 
This system allows staff members to create, update, cancel, search and view events taking place, while allowing students to register, view, search, cancel registrations and view their registration status. 
This system makes use of OOP principles, including encapsulation, abstraction, inheritance and polymorphism, as well as handling file input and output, allowing the system to save and load events effectively. 

Features
Staff Members:
-	Create events
-	Update events
-	View all events and allow for sorting by name or date
-	Cancel events
-	Seach event by name or date 
-	View all registered and waitlisted students
Students:
-	Register for events
-	Cancel registration
-	View registration status
-	Search for events by name or date
System:
-	Allows for input validation (integers, strings, dates, time)
-	Enables event sorting (name, date)
-	Allows for file saving and loading to keep events persistent
-	Prevents duplicate event registration 
-	Ensures automatic promotion from event waitlist to registered students 

Technologies Used
-	Java Programming Language 
-	Apache NetBeans IDE
-	OOP (Object- Oriented Programming)
-	File handling
-	ArrayLists
-	Java LocalDate and LocalTime API

Classes
Main class
-	CampusEventManagementSystem.java
Core functionality classes
-	Event.java
-	EventManager.java
User Classes
-	Person.java
-	Student.java
-	Staff.java

How to run the program
1.	Download and unzip .zip file 
2.	Open project in Apache NetBeans IDE
3.	Clean build and compile the project
4.	Run the main class (CampusEventManagerSystem.java)
5.	Main menu will open
6.	Select role (Staff or Student)
7.	Follow the menu that will be displayed after role selection 

File Storage
All events are permanently stored in AllEvents.txt.
Each stored event includes its ID, Name, Date, Time, Location, Maximum Participants, Registered Students and Waitlisted Students.
Example: 01|Market Day|14/05/2026|10:00|Room1|3|1111,2222,3333|0

How OOP concepts are applied
Encapsulation
Private attributes are defined, with getter and setter methods in the Event class.

Inheritance
Staff members and students inherit from the User class.

Polymorphism
Methods are overridden depending on if a user is a staff member or student.

Abstraction
The system separates its logic and user interaction into different classes. 

Author
Name: Venesia Swartz
Currently doing my final year in my degree, BScIT, specialising in Software Development

References
AlgoMaster, 2026. Date & Time Overview. [Online] 
Available at: https://algomaster.io/learn/java/date-time-overview
[Accessed 01 April 2026].
Data Camp, n.d. Java Create & Write Files. [Online] 
Available at: https://www.datacamp.com/doc/java/create-&-write-files
[Accessed 02 April 2026].
GeeksforGeeks , 2026. ArrayList in Java. [Online] 
Available at: https://www.geeksforgeeks.org/java/arraylist-in-java/
[Accessed 31 March 2026].
GeeksforGeeks, 2026. Java Tutorial. [Online] 
Available at: https://www.geeksforgeeks.org/java/java/
[Accessed 31 March 2026].
w3schools, n.d. Java Tutorial. [Online] 
Available at: https://www.w3schools.com/java/
[Accessed 01 April 2026].






