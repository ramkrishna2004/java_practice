import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
class Binary1{
    static void  simpleBinarySearch(){
        List<Integer> numbers = new ArrayList<>();
        numbers.add(0, 10);
        numbers.add(1, 44);
        numbers.add(2,0);
        numbers.add(3, 5);
        numbers.add(4, 33);
        Scanner in=new Scanner(System.in);
        System.out.println("enter key value");
        int key=in.nextInt();
        int index=Collections.binarySearch(numbers,key);
        System.out.println(index);
}
}
class Binary2{
    static void BinarySearchInString(){
         List<String> names=new ArrayList<>();
        names.add("Rama Krishna");
        names.add("Siva Krishna");
        names.add("Naveed Ibraim");
        names.add("Mohan");
        Scanner in=new Scanner(System.in);
        System.out.println("enter value to find ");
         
        String key=in.nextLine();
        int index=Collections.binarySearch(names,key);
        System.out.println(index); 
        in.close();
    }
}
class Books{
    String author;
    String title;
    String year;
    Date date;
    Books(String author,String title,String year){
        this.author=author;
        this.title=title;
        this.year=year;
    }
    void convertingStringToDate(){
        DateTimeFormatter dateFromatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date=LocalDate.parse(year, dateFromatter);
    }
    Date getDate(){
        return date;
    }
}
class Binary3{
    void Binary(){
         Comparator<Books> yComparator=new Comparator<Books>();
    }
}
public class BinarySearchDemo {
    public static void main(String[] args) {
        Binary1.simpleBinarySearch();
        Binary2.BinarySearchInString();
    }
}
