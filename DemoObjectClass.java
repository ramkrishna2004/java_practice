
class China {
    int a;
    int b;
    China(int a,int b){
        this.a=a;
        this.b=b;
    }
    public boolean equals(Object o){
        China o2=(o) new China(a, b);
         
       return true;
    }
}


public class DemoObjectClass {
    public static void main(String[] args) {
        China obj=new China(10 , 20);
        obj.equals(obj);
        obj.hashCode();
    }
}
