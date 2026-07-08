import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts=new ArrayList<>();

    public boolean createAccount(int acc,String name,double bal){
        if(searchAccount(acc)!=null) return false;
        accounts.add(new Account(acc,name,bal));
        return true;
    }

    public Account searchAccount(int acc){
        for(Account a:accounts){
            if(a.getAccountNumber()==acc) return a;
        }
        return null;
    }

    public boolean deposit(int acc,double amt){
        Account a=searchAccount(acc);
        if(a==null) return false;
        a.deposit(amt);
        return true;
    }

    public boolean withdraw(int acc,double amt){
        Account a=searchAccount(acc);
        if(a==null) return false;
        return a.withdraw(amt);
    }

    public boolean transfer(int from,int to,double amt){
        Account s=searchAccount(from);
        Account r=searchAccount(to);
        if(s==null||r==null) return false;
        if(s.withdraw(amt)){
            r.deposit(amt);
            return true;
        }
        return false;
    }

    public int totalAccounts(){
        return accounts.size();
    }
}
