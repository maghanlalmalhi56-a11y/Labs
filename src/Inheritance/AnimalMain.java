package Inheritance;
public class AnimalMain {
    static void main() {
        System.out.println( " This is multilevel inheritance \n");
        System.out.println(" ****** Parent class(Animal) ******");
        Animal A1=new Animal();
        A1.eating();
        System.out.println("****** child class(cat) ******");
        Cat cat =new Cat();
        cat.eating();
        cat.Sound();
        System.out.println("****** child class(dog) ******");
        Dog dog=new Dog();
        dog.bark();
        dog.eating();
    }
}
