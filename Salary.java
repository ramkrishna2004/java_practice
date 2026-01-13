class GrossSalary{
    int basicSalary;
    int da;
    int hra;
    int it;
    int pf;
    int pt;
    int toatalTax;
    int netSalary;
    
    String EmployeeName;

    GrossSalary(int basicSalary,int da,int hra,int it,int pf,int pt,String EmployeeName){
        this.basicSalary=basicSalary;
        this.da=da;
        this.hra=hra;
        this.it=it;
        this.pf=pf;
        this.pt=pt;
        this.EmployeeName=EmployeeName;
    }
    void grossSalaryCal(){

    }
    void TaxCalculator(){
        toatalTax=da+hra+it+pf+pt;
        netSalary=(toatalTax/100)*basicSalary;
    }
}



public class Salary {
    
}
