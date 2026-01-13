interface Shape{
    void calculateArea();
    void calculatePerimeter();
}
abstract class AbstractShape implements Shape{
       public abstract void calculateArea();
       public abstract void calculatePerimeter();
}
 class Triangle extends AbstractShape{
    int length;
    int breadth;
    Triangle(int length, int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    public void calculateArea(){
        float area=0.5f*length*breadth;
        System.out.println("area is "+area);
    }
    public void calculatePerimeter(){
        int perimeter=length+breadth;
        System.out.println("perimeter is "+perimeter);
    }
}
 class Rectangle extends AbstractShape{
    int length;
    int breadth;
    Rectangle(int length, int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    public void calculateArea(){
        int area=length*breadth;
        System.out.println("area is "+area);
    }
    public void calculatePerimeter(){
        int perimeter=2*(length+breadth);
        System.out.println("perimeter is "+perimeter);
    }
}
 class ShapeApp {
    public static void main(String[] args) {
        AbstractShape[] shape={new Triangle(20, 40), new Rectangle(10, 5)};
        shape[0].calculateArea();
        shape[0].calculatePerimeter();
        shape[1].calculatePerimeter();
        shape[1].calculateArea();

    }
}
