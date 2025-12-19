



// This is the concept of inheritance (Bank Account and Customer)

class Account {
    // These all are properties
    private String accNo;
    private String name;
    private String address;
    private String phno;
    private String dob;
    protected long balance;

    public Account(String acc, String n, String add, String phno, String dob) {
        accNo = acc;
        name = n;
        address = add;
        this.phno = phno;
        this.dob = dob;
        balance = 0;
    }

    // Method creation
    public String getAccNo() { return accNo; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhno() { return phno; }
    public String getDOB() { return dob; }
    public long getBalance() { return balance; }

    public void setAddress(String add) {
        address = add;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }
}

class SavingAccount extends Account {
    public SavingAccount(String acc, String n, String add, String phno, String dob) {
        super(acc, n, add, phno, dob);
    }

    public void deposit(long amt) {
        balance -= amt;
    }

    public void withdraw(long amt) {
        balance -= amt;
    }
}

class LoanAccount extends Account {
    public LoanAccount(String acc, String n, String add, String phno, String dob) {
        super(acc, n, add, phno, dob);
    }

    public void payEMI(long amt) {
        balance -= amt;
    }

    public void repay(long amt) {
        if (balance == amt) {
            balance = 0;
        }
    }
}

public class Studentchallenge {
    public static void main(String[] args) {
        // Creating object for SavingAccount
        SavingAccount sa = new SavingAccount("12345", "John Doe", "123 Main St", "9876543210", "01-01-1990");

        // Creating object for LoanAccount
        LoanAccount la = new LoanAccount("67890", "Jane Smith", "456 Elm St", "9876543211", "02-02-1985");

        // Printing account details
        System.out.println("Saving Account Details:");
        System.out.println("Account Number: " + sa.getAccNo());
        System.out.println("Name: " + sa.getName());
        System.out.println("Balance: " + sa.getBalance());

        System.out.println("\nLoan Account Details:");
        System.out.println("Account Number: " + la.getAccNo());
        System.out.println("Name: " + la.getName());
        System.out.println("Balance: " + la.getBalance());
    }
}

