package Inheritance;

public class Vehicle {
    static int numOfTyres;

 @Override
  public  String toString(){
     return " No of Tyres : "+ numOfTyres;
 }
    public  static  void  commute(){
        System.out.println(" Cover distance from A to B point by using : "+numOfTyres);
    }
}
