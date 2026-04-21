package Inheritance;
// Single level inheritance In which only super class
public class Employee  {
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    private double salary= 45000;
}
 class Programmer extends  Employee{
   private double bonus =8900;

     public double getBonus() {
         return bonus;
     }

     public void setBonus(double bonus) {
         this.bonus = bonus;
     }
 }
class Employee_Main{
    static void main() {
        Programmer p = new Programmer();
        System.out.println(" Programmer salary : "+ p.getSalary());
        System.out.println(" Programmer bonus : "+ p.getBonus());
    }
}

