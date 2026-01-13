
class Shape{
    void Draw(){
        System.out.println("Draw a shape");
    }
}
class Circle extends Shape{
    void Draw(){
        System.out.println("Drawing a circle");
    }
    void info(){
        System.out.println("spicific circle");
    }
}
class Square extends Shape{
    void Draw(){
        System.out.println("Drawing square ");
    }
    void info(){
        System.out.println("spicific circle");
    }
}
public class DownCasting {
    public static void main(String[] args) {
        Shape shape1=new Circle();
        
        if (shape1 instanceof Circle){
            Circle circle=(Circle) shape1;
            circle.info();
        }

    }
    
}
