import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<Integer>();
        a1.add(10);
        a1.add(20);
        a1.add(30);
        a1.add(40);
        a1.add(50);
        a1.add(60);
        a1.add(70);
        a1.add(10);
        a1.add(1, 15);   // Inserting 15 at index 1
        a1.remove(Integer.valueOf(40));  // Removing the value 40
        a1.set(3, 89988);  // Updating value at index 3
        System.out.println(a1);
        System.out.println("Size: " + a1.size());  // Using size() method
    }
}