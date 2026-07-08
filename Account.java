public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public Account(int accountNumber, String accountHolderName, double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }

    public int getAccountNumber(){ return accountNumber; }
    public String getAccountHolderName(){ return accountHolderName; }
    public double getBalance(){ return balance; }

    public void deposit(double amount){ balance+=amount; }

    public boolean withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
            return true;
        }
        return false;
    }
}

//javac *.java
//java BankingGUI