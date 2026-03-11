import java.io.*;
import java.util.*;
import java.io.FileNotFoundException;
public class Booking{
  private String passportId;
  private String surname;
  private String name;
  private String destination;
  private String classtype;
  private String date;
public Booking (String passportId,String name,String surname,String destination,String classtype,String date){
  this.passportId=passportId;
  this.surname=surname;
  this.name=name;
  this.destination=destination;
  this.classtype=classtype;
  this.date=date;
  }
  public void setName(String name){
      this.name=name;
  }
  public String getName(){
      return name;
   }
   public void setClasstype(String classtype){
      this.classtype=classtype;
  }
  public String getClasstype(){
      return classtype;
   }
  public void setSur(String surname){
         this.surname=surname;
    }
  public String getSur(){
      return surname;
 } 
 public void setPID(String passportId){
 if(passportId.length()==10 && passportId.charAt(0) == 'D'){
    this.passportId=passportId;
    }
 }
 public String getID(){
  return passportId;
 }


 public void setDes(String destination){
 this.destination=destination;
 }
 public String getDes(){
  return destination;
 }
 
 public void setDate(String date){
 this.date=date;
 }
 public String getDate(){
  return date;
 }
 public static void PassengerSearch(String searchName, String searchSurname) {
    String filePath = "C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\PASSENGER DETAILS.txt";
    
    try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\PASSENGER DETAILS.txt"))) {
        String line;
        String name = "";
        String surname = "";
        boolean passengerFound = false;

        // Reading each line of the file
        while ((line = br.readLine()) != null) {
            line = line.trim(); // Remove leading and trailing whitespace

            // Check for each detail and store the values
            if (line.startsWith("NAME:")) {
                name = line.substring("NAME:".length()).trim();
            } else if (line.startsWith("Surname:")) {
                surname = line.substring("Surname:".length()).trim();
            }
            
            // Check if both name and surname match the search query
            if (!name.isEmpty() && !surname.isEmpty()) {
                if (name.equalsIgnoreCase(searchName) && surname.equalsIgnoreCase(searchSurname)) {
                    passengerFound = true;
                    System.out.println("Passenger found: " + name + " " + surname);
                   break; // Exit the loop if passenger is found
                                        
                }
            }
        }

        if (!passengerFound) {
            System.out.println("Passenger not found. Must add passenger first.");
        }

    } catch (IOException e) {
        System.out.println("Error reading the file: " + e.getMessage());
    }
}
  public static Booking bookInfo(){
  Scanner FL = new Scanner(System.in);

    // Collect passportId, name, and surname as inputs
    System.out.println("Enter Passport ID:");
    String passportId = FL.next();

    System.out.println("Enter passenger name:");
    String name = FL.next();

    System.out.println("Enter passenger surname:");
    String surname = FL.next();

    // Destination input
    System.out.println("Enter destination:");
    String destination = FL.next();

    // Date input
    System.out.println("Date of Flight (YYYY-MM-DD):");
    String dateInput = FL.next();
    
    if (isValidDate(dateInput)) {
        System.out.println("Valid date: " + dateInput);
    } else {
        System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        return null;// Exit if the date format is wrong
    }

    // Seat Number
    System.out.println("Enter Seat Number [B1-B11]:");
    String seatNo = FL.next(); // Seat number is a string like "B1", "B2", etc.

    // Class type
    System.out.println("Choose Class Type: A-COMMERCIAL / B-BUSINESS / C-PRIVATE");
    String classtype = FL.next();

    // Time input
    System.out.println("Select TIME to Board (in 24-hour format):");
    int time = FL.nextInt();

    // Check if time is AM or PM
    if (time >= 1200) {
        System.out.println(time + " PM");
    } else {
        System.out.println(time + " AM");
    }

    // Create a new Booking object with the gathered information
    Booking boo = new Booking(passportId, name, surname, destination, classtype, dateInput);

    System.out.println("Booking confirmed for " + destination + " on " + dateInput);
    return boo;
}

    // Method to validate date input
    public static boolean isValidDate(String date) {
        // Split the string based on the hyphen "-"
        String[] day = date.split("-");

        // Check if there are exactly 3 parts (year, month, day)
        if (day.length != 3) {
            return false;
        }

        // Check if the day are of the correct length: YYYY (4 digits), MM (2 digits), DD (2 digits)
        if (day[0].length() == 4 && day[1].length() == 2 && day[2].length() == 2) {
            return true;
        }
        return false;
    }
    public String toString(){
     return "Name: "+name+"\nSurname: "+surname+"\nClass: "+classtype+"\nDate: "+date+"\nDestination: "+destination;
    
    }
    public static void saveBooking(Booking booking){
       
    String filename = "C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\BOOKED FLIGHTS.txt";
    // Use try-with-resources to ensure the writer is closed automatically
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
        writer.println(booking.toString());
        writer.println();
        System.out.println("Booking information saved");
    } catch (IOException e) {
        System.out.println("ERROR!! Booking information not saved: " + e.getMessage());
    }
}

    
    }









   