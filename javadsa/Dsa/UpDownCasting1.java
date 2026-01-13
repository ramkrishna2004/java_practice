
//Before getting into upcasting and down casting first understand type casting 
//type casting is basically assigning to one type of variable to another type 
//eg: double a = 4.5; int n= (int) d;
//similar to type casting In Upcasting - we assign or in technical way converting a sub class reference to parent class 
// and In Downcasting - we assing or in technical convert a superclass refernce to sub class
class Animal{
    void Makesound(){
        System.out.println("shouts");
    }
    
}
class Dog extends Animal{
    void Makesound(){
        System.out.println("method overriding dog barks");
    }

    void barks(){
        System.out.println("dog barks");
    }
}

public class UpDownCasting1 {
    public static void main(String[] args) {
        //Upcasting 

        Animal a = new Dog(); //Animal a =(Animal) new Dog();
        a.Makesound();//returns "method overriding dog barks" 
                      //java uses dynamic dispatch metod that works At run-time, it depends on the type of the object being referred to (not the type of the reference variable) that determines which version of an overridden method will be executed
        //a.barks(); //this line returns error cannot find symbol , becuause method barks was actually belongs to class Dog but object a refering to class Animal
        
        //down casting 
        if (a instanceof Animal ){
            Dog ob = (Dog) a; //assigning or in technical coverting parent class refernce to sub class reference  
            ob.barks();
        }
    }
}

