package Inheritance;

public class InheritanceTest {
    static void main() {
        System.out.println("******* Vehicle *******");
         Vehicle v1=new Vehicle();
          v1.commute();
        System.out.println(v1.toString());
        System.out.println(v1.hashCode());
        System.out.println(v1.getClass());
        
        System.out.println("******* Two_Wheeler *******\n");
         TwoWheeler T1=new TwoWheeler();
         T1.commute();
         T1.balancing();

        System.out.println("******* MotorBike *******\n");
         MotorBike M1 =new MotorBike();
         M1.balancing();
         M1.start();
         M1.commute();
    }
}
