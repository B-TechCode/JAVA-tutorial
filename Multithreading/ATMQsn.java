
//Practise Question Related to ATM for achieving synchronization and multithreading
class ATM{
   synchronized public  void checkBalance(String name){   //if you are not write synchronized keyword then it will simultaneously person to person withdrawing their money.
    System.out.print(name + " Checking ");

    try{Thread.sleep(1000);}catch(Exception e){}
    System.out.print("Balance");

    }

   synchronized public void withdraw(String name,int amount){
    System.out.println(name + " withdrawing ");

    try{Thread.sleep(1000);}catch(Exception e){}
    System.out.println(amount);

        
    }
}

class Customer extends Thread{
    ATM atm;
    String name;
    int amount;
    Customer(String n, ATM a, int amt){   //parameterized constructor
        name=n;
        atm=a;
        amount=amt;

    }

    public void useATM(){
        atm.checkBalance(name);
       atm. withdraw(name, amount);

    }
    public void run(){
        useATM();
    }
} 


public class ATMQsn {
    public static void main(String[] args) {
        ATM atm=new ATM();
        Customer c1=new Customer("Smith", atm, 100);
        Customer c2=new Customer("John", atm, 200);
        c1.start();
        c2.start();
        
    }
    
}
