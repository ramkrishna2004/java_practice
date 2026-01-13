//Need of up and down casting in java
import java.util.ArrayList;
import java.util.List;

class Employee {
    String name;
    Employee(String name){
        this.name=name;
    }
    void working(){
        System.out.println(name+"is working");
    }    
 }
class BenchMuthyam extends Employee{
    BenchMuthyam(String name){
        super(name);
    }
    void working(){
        System.out.println(name+"ready to eliminate :(");
    }
    void pulihora(){
        System.out.println(name+"mix pulihora with other bench mates:)");
    }
}
class Manager extends Employee{
    Manager(String name){
        super(name);
    }
    void working(){
        System.out.println(name+"pani takuva godava ekkuva");
    }
    void status(){
        System.out.println(name+"is  whatsapp uncle");
    }
}
public class UpDownCasting2 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        //upcasting 
        employees.add(new Manager("rama krishna")); //upcasting
        employees.add(new BenchMuthyam("Naveed")); //upcasting
        employees.add(new Employee("Leela ")); //upcasting
        employees.add(new BenchMuthyam("Balu")); //upcasting
        employees.add(new BenchMuthyam("Vivek")); //upcasting
        //downcasting
        for(Employee employee : employees){
            employee.working();//polymorphic cell
                if(employee instanceof Manager){
                    Manager manager=(Manager) employee;//downcasting
                    manager.status();
                }
                else{
                    BenchMuthyam benchMuthyam=(BenchMuthyam) employee;
                    benchMuthyam.pulihora();                }
        }

    }
}

//conclusion
/* The above case is the best example to convince the advantage of upcasting and down casting over basic inheritance
 * >In this case we had stored different types of clasess objects in one parent class object to treat them uniformly
 * >we had creted a list named employees type of Employee 
 * >clasess Manager and BenchMuthyam are two subclasess of Employee
 * >now i had store instaces of two type of clasess Manager and BenchMuthyam in sigle type of List i.e, Employee
 * >This process is called upcasting 
 * >now to access the specific submethods of that subclasess , we have to use down casting 
 */