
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
