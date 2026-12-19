



    class bankaccount{
      String  accountHolder;
    private  int balance;
    
    
bankaccount(String accountHolder , int balance){
    this.accountHolder=accountHolder;
    this.balance=balance;
}

public int getBalance() {
    return balance;
}
public void setBalance(int balance) {
    this.balance = balance;
}
  void deposit(int amount){

System.out.println("Deposite the ammount in the bank");
this.balance=this.balance+amount;

    }
void withdraw(int amount){
    System.out.println("Withdraw your money ");
    this.balance=this.balance-amount;
}


class transaction{

    void displayTransaction(){
        System.out.println(" your transaction is completed");
    }

}
}

 class Main{
public static void main(String[] args) {
        
        bankaccount b1=new bankaccount("saneeya", 5000);
        b1.deposit(2000);
        b1.withdraw(1000);
        
        System.out.println("Name: " + b1.accountHolder);
        System.out.println(b1.getBalance() +"  gets the updated balance");



        //OuterClass.InnerClass reference = outerObject.new InnerClass();
   bankaccount.transaction t1 = b1.new transaction();  
   t1.displayTransaction();
    }




    


}
    