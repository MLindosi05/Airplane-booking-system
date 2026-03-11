import java.util.*;
public class Passanger{
 private String name;
 private String surname;
 private String Id;
 private String phoneNo;
 private String passportNo;
 private  String passengerLocation;
public Passanger(String name,String surname,String Id,String phoneNo,String passportNo){
this.name=name;
this.surname=surname;
this.Id=Id;
this.phoneNo=phoneNo;
this.passportNo=passportNo;
//this.passengerLocation=passengerLocation;
}
  public void setSur(String surname){
         this.surname=surname;
    }
  public String getSur(){
      return surname;
 }
public void setName(String name){
  this.name=name;
  }
public String getName(){
  return name;
 }
 public void setId(String Id){
 this.Id=Id;
 }
 public String getID(){//must be the same as the original Identity number
  return Id;
 }
 public void setPhone(String phoneNo){//IT must be a 10 digit number , start with zero 
 this.phoneNo=phoneNo;
 }
 public String getPhoneNo(){
  return phoneNo;
 }
  public void setPPno(String passportNo){
 this.passportNo=passportNo;
 }
 public String getPPno(){
  return passportNo;
 }
  /**public void setLoc(String passengerLocation){
 this.passengerLocation=passengerLocation;
 }
 public String getLoc(){
  return passengerLocation;
 }
**/
 public String toString(){
  return("NAME: "+name+"\nSurname: "+surname+"\nPASSENGER ID: "+Id+"\nCELLPHONE :+"+phoneNo+"\nPASSPORT NUMBER: "+passportNo );
 }
 }

 