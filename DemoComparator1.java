import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class DemoComparator1 {
    public static void main(String[] args) {
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(20);
        marks.add(19);
        marks.add(24);
        marks.add(3);
        marks.add(21);
        marks.add(25); 
        System.out.println(marks);
        Comparator<Integer> sorted=Comparator.comparingInt(Integer::intValue);
        Collections.sort(marks,sorted);
        System.out.println(marks);
    }
}
