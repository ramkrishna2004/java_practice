public class StaticBlock {

    {
        System.out.println("instance block1");
    }
    {
        System.out.println("instance block2");
    }
    static {
        System.out.println("static block1");
    }
   
    static {
        System.out.println("static block2");
    }
    public static void main(String[] args) {
        StaticBlock ob=new StaticBlock();
    }
}
/*conclustion 
 * static and instace blocks need not to called explicitly they will executed at the time of object creating
 * if a class contatains multiple static and instance blocks static blocks execute first in order of code and similarly instance blocks execute
 * Static blocks are used for intializing static variables and the code that needs to run only once when class loaded
 * instance blocks are used for intializing instance variables and the code that need to run every time when instance is created
 */