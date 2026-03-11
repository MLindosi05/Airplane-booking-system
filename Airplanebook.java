import java.util.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
public class Airplanebook{
 public static void main(String[]args){
 Scanner px=new Scanner(System.in);
  Addpassenger addp =new  Addpassenger();
   int a=0;
 do{
    System.out.println("[Welcome to Swift-Airline System]");
    System.out.println("1. Register Passenger");
    System.out.println("2. View Flight schedules ");
    System.out.println("3. View Available Flights");
    System.out.println("4. MyFlights");
    System.out.println("5. Book Flight");
    System.out.println("6. Close Application ");
    System.out.println("SELECT OPTIONS: ");
    a=px.nextInt();
    switch(a){
      case 1:
            System.out.println("You can register a passanger now !!");
           System.out.println("Enter amount of Passengers:");
           int p=px.nextInt();
          addp.addPassenger(p);  
          addp.savePassenger();    
           break;
                 case 2:
             System.out.println(" - TODAY FLIGHTS SCHEDULE - ");
             System.out.println("*******************");
             
              try{
               BufferedReader pr=new BufferedReader(
               new FileReader("C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\PASSENGER DETAILS.txt"));
               String t;
               while((t=pr.readLine()) !=null){//used the null because when it is reading what is in the txt file ,at the end it prints outs null so we exclude that
              System.out.println(t);
               }
               pr.close();
 
 
               }catch(Exception e){
                return;
                }
               break;
      case 3:
             System.out.println("My Flights displayed");
              try{
               BufferedReader fr=new BufferedReader(
               new FileReader("C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\AIRPLANES CREATED.txt"));
               String s;
               while((s=fr.readLine()) !=null){//used the null because when it is reading what is in the txt file ,at the end it prints outs null so we exclude that
              System.out.println(s);
               }
               fr.close();
 
               }catch(Exception e){
                return;
                }
               break;
      case 4:
            System.out.println("Welcome to MyFlight Page");
           /**This program must then require user password ,username , to access this information as it is private ;
           this must then display all the information or history about that particular passenger 
           Using HASHMAPS will help in incrementing or security of the passenger.
           
           **/
            addp.userLogin();
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            break;
            
            
     case 5:
            System.out.println("BOOKING SYSTEM:");
    System.out.println("Please enter the passenger's name:");
    String name = px.next();
    System.out.println("Please enter the passenger's surname:");
    String surname = px.next();
    
    // Call the search method to verify if the passenger is registered
    addp.Booking(name, surname);
    //String destination,String classtype,String date

System.out.println("Book for " + name + "? (Yes/no):");
String booked = px.next();

if (booked.equalsIgnoreCase("Yes")) {
    // Collect additional booking details
    Booking booking = Booking.bookInfo(); // This method should return a Booking object
    if (booking != null) {
        Booking.saveBooking(booking); // Save the booking if it's not null
    }
} else {
    System.out.println("Booking Canceled!!");
}

            
      case 6:
            System.out.println("Thanks for using the Application bye");
      }
      }while(a!=6);
      
  }
  }
  

 
 
 


 