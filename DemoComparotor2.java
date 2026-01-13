import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Student{
    String name;
    int age ;
    String grade;
    Student(String name,int age,String grade)
    {
        this.name=name;
        this.age=age;
        this.grade=grade;
    }
    void display()
    {
        System.out.print("\n");
        System.out.println("Name of student is "+name);
        System.out.println("His age is"+age);
        System.out.println("His grade is"+grade);
    }
    public int getAge(){
        return age;
    }
}
class Employee{
    int sno;
    String name;
    int salary;
    Employee(int sno,String name,int salary){
        this.sno=sno;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println(sno);
        System.out.println(name);
        System.out.println(salary);
    }
    public int getSno(){
        return sno;
    }
}
class ComparatorDemo{
    void studentSorting(){
           Scanner in = new Scanner(System.in);
        
        System.out.println("enter number of students:");
        int noOfStudnet=in.nextInt();
        in.nextLine();
        ArrayList<Student> studentList= new ArrayList<>();
        Comparator<Student> ageComparator = Comparator.comparingInt(Student::getAge);
        for(int i=0;i<noOfStudnet;i++){
        System.out.println("enter name of student");
        String name=in.nextLine();
        System.out.println("enter age of student");
        int age=in.nextInt();
        System.out.println("enter grade of student");
        in.nextLine();
        String grade=in.nextLine();
        Student student=new Student(name,age,grade);
        studentList.add(student);
        }
        in.close();
        for(Student student:studentList){
            student.display();
        }
        
        System.out.println("student list after sorting the list on basis of comparing age ");
        studentList.sort(ageComparator); 
        for(Student student:studentList){
            student.display();
        }
    }
    void employeeSorting(){
               Scanner in = new Scanner(System.in);
        
        System.out.println("enter number of students:");
        int noOfEmployee=in.nextInt();
        in.nextLine();
        ArrayList<Employee> employeeList= new ArrayList<>(); 
        Comparator<Employee> snoComparator=Comparator.comparingInt(Employee::getSno);
        for(int i=0;i<noOfEmployee;i++){
        System.out.println("enter name of Employee");
        String name=in.nextLine();
        System.out.println("enter sno of Employee");
        int sno=in.nextInt();
        System.out.println("enter Salary of Employee");
        
        int salary=in.nextInt();
        Employee emp=new Employee(sno,name,salary);
        employeeList.add(emp);
        }
        in.close();
        for(Employee emp:employeeList){
            emp.display();
        }
        
        System.out.println("student list after sorting the list on basis of comparing age ");
        employeeList.sort(snoComparator); 
        for(Employee emp:employeeList){
            emp.display();
        }
    }
    

    
}

public class DemoComparotor2 {
    public static void main(String[] args) {
    ComparatorDemo obj=new ComparatorDemo();
    obj.employeeSorting();
    obj.studentSorting();
}
}