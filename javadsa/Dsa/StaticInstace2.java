public class StaticInstace2 {
    int k;
    StaticInstace2(){
        this.k=10;
    }
    static int l=20;
    void i2(){
        System.out.println("instance method 2");
    }
    static void s1(){ 
        System.out.println("static method 1");
    }
    void i(){
        System.out.println(l);
        System.out.println("instance method 1");
        i2();
        s1();
    }
    static void s2(){ 
        System.out.println("static method 2");
    
    }
    public static void main(String[] args) {
        s1();
        StaticInstace2 ob =new StaticInstace2();
        ob.i();
    }
}
//conclusion
//Instance and static blocks
//We can call or use static variables and static methods in both static and instance methods directly 
//* static -> staic 
//  static -> instance 
//  instance -> instace 

//we can't call or use instace varaibles and instance methods in static variables directly 