interface Bank{
    void deposit(double amount);
    void whithdraw(double amount);
    double getBalance();
}
class SavingsAccount implements Bank{
    private double balance;
    public void deposit(double amount){ 
        balance+=amount;
    }
     public void whithdraw(double amount){ 
        if(balance>=amount){
        balance-=amount;
        }
        else{
            System.out.println("you have insufficent funds");
        }
    }
    public double getBalance(){
        return balance;
    }
    
}
class CheckingAccount implements Bank{
     private double balance;
    public void deposit(double amount){ 
        balance+=amount;
    }
     public void whithdraw(double amount){ 
        if(balance>=amount){
        balance-=amount;
        }
        else{
            System.out.println("you have insufficent funds");
        }
    }
    public double getBalance(){
        return balance;
    }
}

public class Customer {
    private String name;
    private BankAccount[] accounts;
    
}
