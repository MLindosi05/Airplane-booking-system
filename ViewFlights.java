import java.util.*;
import java.util.ArrayList ;
public class ViewFlights{
 Scanner FL=new Scanner(System.in);
 private ArrayList<Booking>book  = new ArrayList<>();
  Booking bk1=new Booking(name,surname,classtype,date,destination);
   
   
  // Passanger pa1 = new Passanger(name, surname, Id, phoneNo, passportNo);
  //          passengerL.add(pa1);


 String filename = "C:\\Users\\Student\\Desktop\\Projects\\Airplane booking system\\databases\\BOOKED FLIGHTS.txt";
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (Booking bk2 : book) {
                writer.println(pax.toString());
                writer.println();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Passenger details saving error");
            e.printStackTrace();
        }
    }


}