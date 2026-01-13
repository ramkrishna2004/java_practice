 interface Shape{

   int CalculateArea();
}
class Rectangle implements Shape{
    public int CalculateArea(){
        int area=10*10;
        return area;
    }
}
class Circle implements Shape{
    public int CalculateArea(){
        int area=3*10*10;
        return area;
    }

    
}
public class Task1 {
    public static void main(String[] args) {
        Circle ob=new Circle();
        int area=ob.CalculateArea();
        System.out.println(area);
    }
}
