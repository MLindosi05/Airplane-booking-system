import java.util.*;
import java.util.ArrayList;

public class Flight{
  private int date;//   dd/mm/yyyy
  private int seatNo;//seats from B1-B31
  private String classtype;//Include Commercial ,Business class, First-class
  private String Destination;//JHB>>DBN>>CPT
  private double time;
  public Flight(int date,int seatNo,String classtype,String Destination,double time){
  this.date=date;
  this.seatNo=seatNo;
  this.classtype=classtype;
  this.Destination=Destination;
  this.time=time;
  }
  public void setDate(int date){
    this.date=date;
  }
  public int getDate(){
   return date;
 }
 public void setSeat(int seatNo){
    this.seatNo=seatNo;
  }
  public int getSeatNo(){
   return seatNo;
 }
  public void setDestination(String Destination){
    this.Destination=Destination;
  }
  public String getDestination(){
   return Destination;
 }
 public void setTime(double time){
    this.time=time;
  }
  public double getTime(){
   return time;
 }
 
 

}