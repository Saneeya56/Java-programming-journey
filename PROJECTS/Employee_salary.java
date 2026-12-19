


 class Employee{
    String Employee_name;
   private int Employee_salary;


     Employee(String Employee_name, int Employee_salary){
        this.Employee_name=Employee_name;
        this.Employee_salary=Employee_salary;
     }

     public int getEmployee_salary() {
         return Employee_salary;
     }

     public void setEmployee_salary(int employee_salary) {
         Employee_salary = employee_salary;
     }

     void displayDetails(){
        System.out.println( " Name of employee : "+Employee_name);
        System.out.println(" Salary of employee : "+ getEmployee_salary());
     }

     class salaryDetails{

        void displaySalaryDetails(){
            System.out.println("Employee salary details");
        }

     }
 }  class Main{
    public static void main(String[] args) {
        Employee e1 =new Employee("saneeya", 30000);
        e1.setEmployee_salary(35000);
        e1.displayDetails();


        Employee.salaryDetails s1=e1.new salaryDetails();
        s1.displaySalaryDetails();
    }

 }






