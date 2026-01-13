abstract class Animal{
    abstract void makeSound();
}
class Dog extends Animal{
    void makeSound(){
        System.out.println("Dog barks .....");
    }
}
class Cat extends Animal{
    void makeSound(){
        System.out.println("Cat makes meow sound....");
    }
}
public class Task2 {
    public static void main(String[] args) {
        
        Animal animals[]={new Dog(),new Cat()};
    
        for(Animal animal : animals){
            animal.makeSound();
        }
    }
}
