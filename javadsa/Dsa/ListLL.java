import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ListLL {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<Integer>();
        Scanner in = new Scanner(System.in);
         for(int i=0; i<10;i++){
            int num=in.nextInt();
            l.add(num);
         }
        List<Integer> l2=new ArrayList<>();
        l2.add(12);
        l2.add(23);
        l2.add(2);
        l2.add(34);
        l2.add(34);
        System.out.println(l.size());
        System.out.println(l);
        System.out.println(l.get(5));
        System.out.println(l.remove(6));      
        System.out.println(l);
        System.out.println(l.iterator());
        System.out.println(l.addAll(l2));
        System.out.println(l);
        in.close();
    }
}
