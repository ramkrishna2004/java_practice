class BoxingAndUnboxing{
    void boxingAndUnboxing(){
    Integer a=new Integer(20);//Boxing
    //in java.util package there is a class called Number and it has 6 child RapperClasses on of them is Integer . 
    //to the Integer Class we give a parameter to Integer class of int datatype 
    //there is a instance variale **value** in that class 
    //Integer(int value){
        //this.value=value;
    //}
    System.out.println("Boxing was done");
    int x=a.intValue();//unboxing
    System.out.println("unboxing was done");
    System.out.println(x);
    }          
    
    void autoboxingAndUnboxing(){
    Float a=20.00f;//AutoBoxing
    //in java.util package there is a class called Number and it has 6 child RapperClasses on of them is Integer . 
    //to the Float Class we give a parameter to Float class of int datatype 
    //there is a instance variale **value** in that class 
    //Float(int value){
        //this.value=value;
    //}
    System.out.println("auto boxing was done");
    float x=20.00f;//Autounboxing
    System.out.println("auto unboxing was done ");
    System.out.println(x);
    }          
    
}

public class BoxingDemo {
    public static void main(String[] args) {
        BoxingAndUnboxing obj=new BoxingAndUnboxing();
        obj.boxingAndUnboxing();
        obj.autoboxingAndUnboxing();
    }
}
