package week2;

class bank{
    int amount;
    void deposit(int a){
        this.amount = a;

    }
    void checkbalance(){
        System.out.println(amount);
    }

    void withdraw(int b){
        this.amount = this.amount-b;
    }
}

public class BankExample {
    public static void main(String[] args) {
        bank obj = new bank();
        obj.deposit (100000);
        obj.withdraw(1);
        obj.checkbalance();
    }
}
