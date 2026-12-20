


//DYANAMIC METHOD DISPATCH ,INTERFACES,MULTIPLE INTERFACES,ABSTRACT CLASSES,IHGERITANCE,iheritance in interfaces

//DYANAMIC METHOD DISPATCH 

    /*class Vehicle{
        public void start(){
            System.out.println(" starting the vehicle......");
        }

        public void colour(){
            System.out.println(" colour of vehicle is red ");
        }}

        class car extends Vehicle{

            public void start(){
                System.out.println(" starting the car.....");
            }


            public void name(){
                System.out.println(" brand name of car is BMW");
            }
        }
        
     public class Inheritance_Abstract {
    

        public static void main(String[] args) {
            Vehicle obj =new car();

            obj.start();
            obj.colour();
}}*/


// rectangle and cuboid inheritance......


//DYANAMIC METHOD DISPATCH 
    /*class Vehicle{
        public void start(){
            System.out.println(" starting the vehicle......");
        }

        public void colour(){
            System.out.println(" colour of vehicle is red ");
        }}

        class car extends Vehicle{

            public void start(){
                System.out.println(" starting the car.....");
            }


            public void name(){
                System.out.println(" brand name of car is BMW");
            }
        }
        
     public class Inheritance_Abstract {
    

        public static void main(String[] args) {
            Vehicle obj =new car();

            obj.start();
            obj.colour();
}}


// rectangle and cuboid inheritance


class reactangle{

    double length;
    double breadth;

    public double areaOfRectangle(){
        return length*breadth;
    }

    public double perimeterOfRectangle(){
        return 2*(length+breadth);
    }
}

class cuboid extends reactangle{


double height;

public double areaOfCuboid(){
    return 2*(length*breadth+breadth*height+height*length);
}

public double perimeterOfCuboid(){
    return 4*(length+breadth+height);
}
}
public class Inheritance_Abstract{
    public static void main(String[] args) {
        cuboid c1 =new cuboid();

        c1.length=10.2;
      c1.  breadth=7.0;
      c1.height=9.3;


      System.out.println(" area of rectangle is"+ c1.areaOfRectangle());
      System.out.println(" area of cuboid is "+ c1.areaOfCuboid());
      System.out.println(" perimeter of rectangle is"+c1.perimeterOfRectangle());
      System.out.println(" perimetr of cuboid is "+ c1.perimeterOfCuboid());
    }
}


 

// INHERITANCE WITH GETTERS AND SETTERS

class Rectangle {

    private double length;
    private double breadth;

    // Getters and Setters

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    // Rectangle methods

    public double areaOfRectangle() {
        return length * breadth;
    }

    public double perimeterOfRectangle() {
        return 2 * (length + breadth);
    }
}

class Cuboid extends Rectangle {

    private double height;

    // Getter and Setter

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Cuboid methods

    public double areaOfCuboid() {
        return 2 * (getLength() * getBreadth()
                + getBreadth() * height
                + height * getLength());
    }

    public double perimeterOfCuboid() {
        return 4 * (getLength() + getBreadth() + height);
    }
}

public class Inheritance_Abstract {

    public static void main(String[] args) {

        Cuboid c1 = new Cuboid();

        c1.setLength(10.2);
        c1.setBreadth(7.0);
        c1.setHeight(9.3);

        System.out.println("Area of rectangle: " + c1.areaOfRectangle());

        System.out.println("Area of cuboid: " + c1.areaOfCuboid());

        System.out.println("Perimeter of rectangle: " + c1.perimeterOfRectangle());

        System.out.println("Sum of all edges of cuboid: " + c1.perimeterOfCuboid());
    }   
}
    



// EMPLOYEE SALARY PROJRCT USING ABSTRACT AND ENCAPSULATION

abstract class Employee{
    int Employeeid;
    String name;


    public Employee(int Employeeid, String name){
        this.Employeeid= Employeeid;
        this.name=name;
        
    }

    abstract public double calculateSalary();

    public  void displayDetails(){
    System.out.println("Employee ID: " + Employeeid);
    System.out.println("Employee Name: " + name);
}    }
    

 class FullTimeEmployee extends Employee{
    private int monthlySalary;



    public FullTimeEmployee(int Employeeid, String name) {
    super(Employeeid, name);
}

@Override
public double calculateSalary() {
    return monthlySalary;
}

    public int getMonthlySalary() {
        return monthlySalary;
    }
    public void setMonthlySalary(int monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    

    }


class partTimeEmployee extends Employee{
    private int  hoursWorked;
    private int hourlyRate;

    
    public partTimeEmployee(int Employeeid, String name) {
    super(Employeeid, name);
}


    // getters and setters
    public int getHoursWorked() {
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    public int getHourlyRate() {
        return hourlyRate;
    }
    public void setHourlyRate(int hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary(){
        return hoursWorked*hourlyRate;
    }

}

public class Employee_sysytemabstractclass {
    public static void main(String[] args) {
FullTimeEmployee f1 = new FullTimeEmployee(101, "Saneeya");

partTimeEmployee p1 = new partTimeEmployee(102, "tauqeer");


int  Employeeid=10;
String   name="saneeya";
f1.setMonthlySalary(30000);
p1.setHourlyRate(89);
p1.setHoursWorked(9);



f1.displayDetails();
System.out.println("Full Time Salary: " + f1.calculateSalary());

p1.displayDetails();
System.out.println("Part Time Salary: " + p1.calculateSalary());

        
    }
    
}
*/

// **********************INTERFACESS TOPIC START***************************************

/**
 * Create an interface called EmployeePayment that defines the rules for calculating employee salaries.
 


interface EmployeePayment{

    public double calculateSalary();
    public void displayDetails();
}


class FullTimeEmployee implements EmployeePayment{

    String name;
     int employeeId;
    double monthlySalary;


    public FullTimeEmployee(String name, int employeeId,double monthlySalary)
    {
        this.name=name;
        this.employeeId=employeeId;
        this.monthlySalary=monthlySalary;
    }


    public double calculateSalary(){
        return monthlySalary;
    }
public  void displayDetails(){
    System.out.println(" display the details"+ name+ employeeId+ monthlySalary);
}

}
class PartTimeEmployee implements EmployeePayment{

     double hoursWorked;
 double hourlyRate;
 String name;
int employeeId;

 public  PartTimeEmployee(double hoursWorked,double hourlyRate,String name,int employeeId){
    this.hourlyRate=hourlyRate;
    this.hoursWorked= hoursWorked;
    this.name=name;
    this.employeeId=employeeId;
 }


 public double calculateSalary(){
        return hoursWorked*hourlyRate;
    }
    
public  void displayDetails(){
    System.out.println(" display the details"+ name+ employeeId+ +calculateSalary());
}
}
public class Inheritance_Abstract {
    public static void main(String[] args) {
        FullTimeEmployee f1 =new FullTimeEmployee("sanu", 101, 6000);
PartTimeEmployee p1 =new PartTimeEmployee(7, 9, "pie", 102);

        f1.displayDetails();
System.out.println(f1.calculateSalary());
        p1.displayDetails();
        System.out.println(p1.calculateSalary());

    }

    
}

// MULTIPLE INTERFACES 


interface work{
    public void dowork();
}
interface Salary{
    public double getSalary();
}
class Employee implements  work,Salary{
    String name;
    double Salary;

    Employee(String name,double Salary){
        this.name=name;
        this.Salary=Salary;
    }

    
    public void dowork(){
        System.out.println(" Employee is working");
    }
    


    public double getSalary(){
      return Salary;

    }

}public class Inheritance_Abstract{
    public static void main(String[] args) {
        Employee e1 =new Employee("saneeya", 10000);

        e1.dowork();
        System.out.println(e1.getSalary());
    }
}


//INHERITANCE IN INTERFACES
// VEHICLE SYSTEM


interface vehicle{
    public void start();
}

interface car extends vehicle {
    public void drive();
}

class ElectricCar implements vehicle,car {
        public void start(){
            System.out.println("car is starting");
        }

         public void drive(){
            System.out.println(" driving the car");
         }
}
public class Inheritance_Abstract{
    public static void main(String[] args) {
        ElectricCar e1 =new ElectricCar();
        e1.start();
        e1.drive();;
    }
}


//📱 Problem: Smartphone Management System
// POLYMORPHSIMS

interface calling{
    public void makeCall();
    public void callStatus();

}interface camera{
    public void takePhoto();
    public void cameraStatus();
}

interface smartFeatures extends calling,camera{

    abstract public void useAi();

    private void securityCheck(){
        System.out.println(" security checking");
    }
        default  public void secureMode(){
            securityCheck();
            System.out.println(" secure mode is on");
        }

}
 class Smartphone implements smartFeatures{
    private String brand;

    public Smartphone(String brand){
        this.brand=brand;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
        public void takePhoto(){
            System.out.println("  taking a snap");
        }
            public void callStatus(){
                System.out.println(" calling status active");
            }
    public void makeCall(){
        System.out.println(" calling tauqii ji.....");
    }

          public void cameraStatus(){
            System.out.println(" camera staus active");
          }
      public void useAi(){
        System.out.println(" using chatgpt as ai");
      }
      @Override
public void secureMode(){
    System.out.println ( brand + " : brand name and security checking with secure mode on");
}

 }public class Inheritance_Abstract {
 
    public static void main(String[] args) {
        
        smartFeatures phone= new Smartphone(" motorola");

        phone.secureMode();
    

        calling obj1=new Smartphone(" samsumg");
        obj1.callStatus();
        obj1.makeCall();

        camera cam1=new Smartphone(" oneplus");
        cam1.takePhoto();
        cam1.cameraStatus();
        

        Smartphone allrounder1=new Smartphone(" iphone");
        allrounder1.callStatus();
        allrounder1.cameraStatus();
        allrounder1.takePhoto();
        allrounder1.makeCall();
        allrounder1.secureMode();
    }
 }


// PRACTICE SET 11 CODE WITH HARRY


abstract class pen{
    abstract void write();
    abstract void refill();
}

class fountainPen extends pen{
    public void write(){
        System.out.println(" writing with pen");
    }
    public void refill(){
        System.out.println(" refill the pen");
    }
     public void changeNib(){
        System.out.println(" changing the nib of the pen");
     }
} public class Inheritance_Abstract {

    public static void main(String[] args) {
        fountainPen p1 =new fountainPen();
        p1.write();
        p1.refill();
        p1.changeNib();
    }
}

// Q3 BELOW

class monkey{
    public void jump(){
        System.out.println(" monkey is jumping");
    }
    public void bite(){
        System.out.println(" monkey bites");
    }
}

interface basicAnimal {
    void eat();
    void sleep();
}
class human extends monkey implements basicAnimal{

    void speak(){
        System.out.println(" speaking....");
    }

     public void eat(){
        System.out.println(" eating..");
    }
public void sleep(){
    System.out.println(" sleeping....");
}
}public class Inheritance_Abstract{
    public static void main(String[] args) {
        monkey m1= new monkey();
        m1.jump();
    }
}*/
