import java.util.*; 
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class Addpassenger {
    private ArrayList<Passanger> passengerL = new ArrayList<>();
    private HashMap<String ,String>loginMap=new HashMap<>();
    public void addPassenger(int p) {
        Scanner ap = new Scanner(System.in);
        for (int x = 0; x < p; x++) {
            System.out.println("Provide details for passenger: " + (x + 1) + ":");
            System.out.println("Enter Name of Passenger:");
            String name = ap.next();
            System.out.println("Enter Surname of Passenger:");
            String surname = ap.next();
            String Id;

            // Loop for Passenger ID input
            while (true) {
                System.out.println("Passenger ID (must be 13 digits):");
                Id = ap.next(); // Read input as a String

                // Validate ID
                if (Id.length() == 13) {
                    boolean isValid = true;
                    for (int i = 0; i < Id.length(); i++) {
                        char c = Id.charAt(i);
                        if (c < '0' || c > '9') { // Correct character check
                            isValid = false;
                            break;
                        }
                    }
                    if (isValid) {
                        break; // Exit loop if valid
                    }
                }
                System.out.println("Invalid ID. Please enter a 13-digit number.");
            }

            System.out.println("Valid Passenger ID entered: " + Id);

            // Loop for Phone Number input
            String phoneNo;
            while (true) {
                System.out.println("Phone number (11 digits starting with 0):");
                phoneNo = ap.next();

                if (phoneNo.length() == 11 && phoneNo.charAt(0) == '0') {
                    break; 
                } else {
                    System.out.println("Please enter a valid 11-digit Contact Number starting with 0.");
                }
            }
        String passportNo;
while (true) {
    System.out.println("PASSPORT NUMBER (9 digits, starts with D): ");
    passportNo = ap.next();
    if (passportNo.length() == 10 && passportNo.charAt(0) == 'D') {
        // Check if the remaining characters are digits
        boolean isValid = true;
        for (int i = 1; i < passportNo.length(); i++) {
            char c = passportNo.charAt(i);
            if (c < '0' || c > '9') { // Ensure only digits
                isValid = false;
                break;
            }
        }

        if (isValid) {
            break; // Valid passport number, exit loop
        } else {
            System.out.println("Please enter a valid 10-digit Passport Number starting with D, followed by 9 digits.");
        }
    } else {
        System.out.println("Please enter a valid 10-digit Passport Number starting with D.(Start with the letter D");
    }
}
            
            Passanger pa1 = new Passanger(name, surname, Id, phoneNo, passportNo);
            passengerL.add(pa1);
            loginMap.put(passportNo,name+" "+surname);
            System.out.println("Passenger Created++");
        }
    }

    // Method to save passengers to file
    public void savePassenger() {
        String filename = "C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\PASSENGER DETAILS.txt";
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (Passanger pax : passengerL) {
                writer.println(pax.toString());
                writer.println();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Passenger details saving error");
            e.printStackTrace();
        }
    }
    
    public void Booking(String name, String surname) {
        System.out.println("Verifying passenger...");
        // Call the PassengerSearch method from Booking class
        Booking.PassengerSearch(name, surname);
    }
    public void userLogin(){
    Scanner ap=new Scanner(System.in);
   // System.out.println("Enter passport ID: ");
   // String passportNo=ap.next();
    System.out.println("Enter name : ");
    String name=ap.next();
    System.out.println("Enter surname : ");
    String surname=ap.next();
    String fulldetails=name+" "+surname;
    
    if(loginMap.containsKey(name) && loginMap.get(name).equals(fulldetails)){
      System.out.println("Welcome back (*"+name +"*):Login Success!");
      showPassInfo(name,surname);
    }else{
     System.out.println("login Failed ! Invalid credentials");
    }
    }
    public void showPassInfo(String name,String surname){
     try(BufferedReader reader=new BufferedReader(new FileReader("C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\BOOKED FLIGHTS.txt"))){
       String line="";
       boolean found=false;
       System.out.println("Booking details for: "+name+" "+surname);
       while((line=reader.readLine())!=null){
         if(line.equalsIgnoreCase("Name: "+name)&& reader.readLine().equalsIgnoreCase("Surname: "+surname)){
           found =true;
           System.out.print("Details");
           System.out.println(line);
           System.out.println("Surname"+surname);
           
           while((line =reader.readLine())!=null && !line.isBlank());
           System.out.println(line);
          }
         break;
    
    
    }
    if(!found){
       System.out.println("No booking found for this passenger ");
       }
  }catch(IOException e){
     e.printStackTrace();
  }
    }
   
}
