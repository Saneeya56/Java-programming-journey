

    

    

    /*  1.static class BankAccount {

        String owner;
        int balance;

        void showBalance() {
            System.out.println("Balance: " + balance);
        }

        void deposit(int amount) {
            balance = balance + amount;
            System.out.println("Money deposited!");
        }

        public static void main(String[] args) {
            BankAccount account1 = new BankAccount();

            account1.owner = "Saneeya";
            account1.balance = 1000;

            account1.showBalance();

            account1.deposit(500);

            account1.showBalance();
        }}
    

        
    2.class Mobile{
        String Brand ;
        int prize;

        void showDetails(){
            System.out.println(Brand + " is our mobile brand");
                    System.out.println(prize + " is our mobile prize");

        }public static void main(String[] args) {
            Mobile m1= new Mobile();

            m1.Brand="Samsung" ;
            m1.prize=20000;

            m1.showDetails();

                    Mobile m2= new Mobile();

        m2.Brand="iphone" ;
        m2.prize=70000;

    m2.showDetails();

        }
    }  



   3. class Emplyoee{
  String name;
  int salary ;

  void showDetails(){
    System.out.println(name );
    System.out.println(salary);
  }
  void  increaseSalary( int amount){
    salary =amount+salary;


  }
public static void main(String[] args) {
    Emplyoee e1= new Emplyoee();

    e1.name="saneeya";
    e1.salary=50000;



    e1.showDetails();
    e1.increaseSalary(800);
    e1.showDetails();

        Emplyoee e2= new Emplyoee();
        e2.name="tauqi";
e2.salary=68889;

e2.showDetails();
e2.increaseSalary(800);
e2.showDetails();
}
     }


 4.abstract  class Animal{
    abstract void sound();

    String name ;

    void eat(){
        System.out.println(" animal is eating");
    }
}
class dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
    public static void main(String[] args) {
        dog d1 =new dog();

        d1.sound();
        d1.eat();
    }
}


5.abstract class payment{
    String customerName ;
    abstract void pay(int amount);

    void showCustomer(){
        System.out.println(" customer :" + customerName  );
    }
} class upipayment extends payment{
void pay(int amount){
    System.out.println(" amount payed " + amount + " using upipayment ");

}
}class cardPayment extends payment{
    void pay(int amount){
        System.out.println(" amount payed " + amount +  " using card ");
    }
    public static void main(String[] args) {
     upipayment u1 =new upipayment();
     u1.customerName="saneeya";

        u1.showCustomer();
u1.pay(700000);

     cardPayment c1 =new cardPayment();
     c1.customerName="taura";

   c1.showCustomer();
   c1.pay(83000);
        
    }
}


//ENCAPSULATION


class Student {
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setAge(20);
        

        System.out.println(s1.getAge());
    }
}


6.class student{
    private int marks;

  void  setmarks(int marks){
    this.marks=marks;
 }
  int getmarks(){
return marks;
 }public static void main(String[] args) {
    student s1=new student();
    s1.setmarks(50);
    s1.setmarks(80);
    System.out.println(s1.getmarks());
 }}
    
 
 7.class BankAccount{
    private int balance=1000;

    void  setbalance(int amount){
        if(amount>=0){
       this.balance=amount ;

    System.out.println("amount accpeted");    }
else{
    System.out.println(" amount denied");
}}
   int getbalance(){
    return balance;
   }
   public static void main(String[] args) {
    BankAccount b1 =new BankAccount();

    b1.setbalance(799);
    System.out.println(b1.getbalance());

   }
    }Final challenge: BankAccount



class BankAccount{
    private int  balance =1000;

void setdeposit(int amount){
    if(amount>=0){
        System.out.println("aount accpeted");
        this.balance=this .balance+amount;
    }else{
        System.out.println("amount invalid and deposit rejected");
    }

}int getdeposit(){
    return balance;
}public static void main(String[] args) {
    
    BankAccount b1=new BankAccount();

    b1.setdeposit(500);
    b1.setdeposit(-200);
    System.out.println(b1.getdeposit());
}


    
class Vehicle {
    String brand;
    int speed;

    // Constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Display details
    void showDetails() {
        System.out.println("Brand: " + this.brand);
        System.out.println("Speed: " + this.speed);
    }



    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Toyota", 180);

        v1.showDetails();
    }
}

class mobile{
    String brand;
    int prize;

    mobile(String brand,int prize){
        this.brand=brand;
        this.prize=prize;
    }
    void increaseprize(int amount){
        System.out.println("increce the current prize");
        prize=prize+amount;
        System.out.println(prize);
    }public static void main(String[] args) {
        mobile m1 =new mobile("tata", 80000);

        m1.increaseprize(800);
    }
}



class Emplyoee {
    String name;
    int salary;

    Emplyoee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    void showdetails() {
        System.out.println("Employee name: " + name);
        System.out.println("Employee salary: " + salary);
    }
}

class manager extends Emplyoee {

    manager(String name, int salary) {
        super(name, salary);
    }

    void increaseSalary(int bonus) {
        System.out.println("Salary increased with bonus");
        this.salary = this.salary + bonus;
    }

    public static void main(String[] args) {
        manager m1 = new manager("saneeeya", 40000);

        m1.increaseSalary(9000);
        m1.showdetails();
    }
}
    
 

class BankAccount{
    String  name;
   int balance;

       BankAccount(String name,int balance){
        this.name=name;

        this.balance=balance;

       }


   void showDetails(){
    System.out.println("customer name" + name);
    System.out.println("customer balance"+ balance);
   }
}
class SavingsAccount extends BankAccount{

    SavingsAccount(String name,int balance){
        super(name, balance);
        this.name=name;
        this.balance=  balance;
    }
    void addinterest(int interest){
        this.balance =this.balance+ interest;
        System.out.println(balance);
    }public static void main(String[] args) {
        SavingsAccount s1 =new SavingsAccount(" saneeya   ", 900);

        s1.showDetails();
        s1.addinterest(800);
    }
}
    METHOD OVERIDING AND OVERLOADING POLYMORPHISM  ...overloading neeche


class calculator{

    int num1;
    int num2;
    int num3;

    void multiply(int num1,int num2){
        System.out.println(" multiplying two intergers :"+ num1 *  num2);
    }
    void multiply(int num1,int num2,int num3){
        System.out.println("multiplying 3 intergers : " + num1* num2 *num3);
    }public static void main(String[] args) {
        calculator c1=new calculator();     

c1.multiply(2, 2);
        calculator c2=new calculator();    

        c2.multiply(2, 2, 2);;     
    }
}

class Animal {
    String sound;

    void sound() {
        System.out.println("Animal is making sound: " + sound);
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog is barking");
    }

    void sound(int times1) {
        for (int i = 0; i < times1; i++) {
            System.out.println("Dog barks");
        }
    }

    void sound(int times1, int times2) {
        System.out.println("Dog barks two times");
    }

    public static void main(String[] args) {
        Dog d1 = new Dog();

        d1.sound();
        d1.sound(3);
        d1.sound(5, 9);
    }
}

class animal{
    String sound;

    void sound(){
        System.out.println(" amimal makes sound");
    }}
    class dog extends animal{
        void sound(){
            System.out.println(" dog barks");
        }
    }class cat extends animal{
        void sound(){
            System.out.println(" cat meows");
        }
    }public  class classandobj_learning {
    public static void main(String[] args) {
        
        animal a1 =new dog();
        a1.sound();

        animal a2 =new cat();
        a2.sound();
        
    }
    
    }

    class payment {
    void pay() {
        System.out.println("Payment method");
    }
}

class upipayment extends payment {
    @Override
    void pay() {
        System.out.println("Payment through UPI");
    }
}

class cardPayment extends payment {
    @Override
    void pay() {
        System.out.println("Payment through Card");
    }
}

public class classandobj_learning {
    public static void main(String[] args) {

        payment p1 = new upipayment();
        p1.pay();

        payment p2 = new cardPayment();
        p2.pay();
    }
}
class notification{
    String notification;

    void send(){
        System.out.println(" notification send");
    }
}class emailnotification extends notification{
    void send(){
        System.out.println(" email sended");
    }
}class smsnotification extends notification{
    void send(){
        System.out.println(" sms sended");
    }
}public class classandobj_learning{
    public static void main(String[] args) {
        notification n1=new emailnotification();

        n1.send();

        notification n2=new smsnotification();
        n2.send();
    }
}

class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {

    // Method overriding
    @Override
    void work() {
        System.out.println("Developer is coding");
    }

    // Method overloading
    void work(int hours) {
        System.out.println("Developer coded for " + hours + " hours");
    }

    public static void main(String[] args) {

        Employee e1 = new Developer();
        e1.work();

        Developer d1 = new Developer();
        d1.work(5);

        Employee e2 = new Employee();
        e2.work();
    }
}

class Employee{
    void work(){
        System.out.println(" employee is working");
    }
}class desginer extends  Employee{
   int projects;
   
    void work(){
        System.out.println(" designer is designing");
    }
    void work(int projects){
        System.out.println(" designer created " + projects + " projects ");
    }
}public class classandobj_learning{
    public static void main(String[] args) {

        desginer d1 =new desginer();

        d1.work(6);
        d1.work();
    }
}
    
PRACTICE SET 8

class Employee{
    int salary;
    String name;

    void setsalary(int amount){
        this.salary=amount;
    }
     int getSalary() {
        return salary;
    }void setname(String name){
        this.name=name;
    }String getname(){
return name;
    }
    public static void main(String[] args) {
        Employee e1 =new Employee();

        e1.setsalary(90000);
        System.out.println(e1.getSalary());

        e1.setname("saneeya");
        System.out.println(e1.getname());
    }
}

class cellphone {
    void printing(){
        System.out.println(" phone is printing");
    }
    void ringing(){
        System.out.println("phone is ringing");
    }
    public static void main(String[] args) {
        cellphone c1=new cellphone();

        c1.printing();
        c1.ringing();
    }
}

public class classandobj_learning {

    static class Square {

        void side(int side) {
            System.out.println("Square has " + side + " sides.");
        }

        void calarea(int side) {
            System.out.println("Area of square is " + (side * side));
        }

        void calperimeter(int side) {
            System.out.println("Perimeter of square is " + (4 * side));
        }
    }

    public static void main(String[] args) {

        Square s1 = new Square();

        s1.side(4);
        s1.calarea(4);
        s1.calperimeter(4);
    }
}*/
 