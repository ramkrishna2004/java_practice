
class One<T>//Creating a simple Simple generic class with 1 method 
{
    T a;
    One(T a){
        this.a=a;
    }
    void display(){
        System.out.println(a);
    }
}
class Two<T1,T2>//Creating genric class with two class arguments
{
    T1 a;
    T2 b;
    Two(T1 a,T2 b){
        this.a=a;
        this.b=b;
    }
    void display(){
        System.out.println(a);
        System.out.println(b);
    }
}
class Three<T1 extends Number,T2 extends String>//Creating Generic class with two class arguments and
{                                               //by restricting the Reference Datatype of parameters T1 and T2 i.e, T1 must be refenceobj of Child classes of Number and T2 to the String 
    T1 a;//AutoBoxing
    T2 b;//AutoBoxing
    Three(T1 a,T2 b){
        this.a=a;//AutoUnboxing
        this.b=b;//AutoUnboxing
    }
    void display(){
        System.out.println(a);
        System.out.println(b);
    }
}
public class GenericClass 
{
    public static void main(String[] args) {
        
    
    One<Integer> obj1=new One<Integer>(20);
    obj1.display();

    Two<Integer,Boolean> obj2=new Two<Integer,Boolean>(200,false);
    obj2.display();

    Three<Integer,String> obj3=new Three<Integer,String>(30,"Rama Krishna");
    obj3.display();
    }
}
