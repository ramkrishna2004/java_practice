import java.util.*;
class Base{
    int a;
    int b;
    int c;
    static{
            System.out.println("Base class static block");
    }
    {
        System.out.println("Base class intsant block");
    }
    Base(int a ,int b,int c){
        this.a =a;
        this.b=b;
        this.c=c;
         System.out.println("Base class constructor block");
    }
    void display(){ 
        System.out.println(a+"  "+b+"  "+c);
        System.out.println("Base class display method ");
    }
}
class Child extends Base{
    int a,b;
    static{
            System.out.println("child class static block");
    }
    {
        System.out.println("Child class intsant block");
    }
    Child(int a,int b){
        super(a,b,10);
        this.a=a;
        this.b=b;
        System.out.println("Child class constructor block");
    }
    void display(){
        super.display();
        System.out.println(a+"  "+b);
        System.out.println("Child class display method ");
    }

}
class Main 
{
    public static void main(String[] args) {
        Child obj=new Child(20,30);
        obj.display();
        Child Obj1=new Child(40,40);
        Obj1.display();
    }
}