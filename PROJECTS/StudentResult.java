/*class Student {
    private String name;
    private int rollNo;
    private double marks;


     public Student(String name,int rollNo,double marks){
        this.name=name;
        this.rollNo=rollNo;
        this.marks=marks;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }

     void showDetails(){
        System.out.println(getName());
        System.out.println(getRollNo());
        System.out.println(getMarks());

     }

   void  calculateGrade(){

    if (marks>=90){
        System.out.println(" student passed with 'A' Grade ");
    }else if (marks>=75){
        System.out.println(" student passed with 'B' Grade ");
    }else if (marks>=50){
        System.out.println(" student passed with 'C' Grade ");
    }
    else{
        System.out.println(" student is failed");
    }
   }}

class GraduateStudent extends Student {

    public GraduateStudent(String name, int rollNo, double marks) {
    super(name, rollNo, marks);
}

@Override
void showDetails(){
    System.out.println("show graduate student details");
    super.showDetails();

}


}class Main{
    public static void main(String[] args) {
        
        Student s1=new GraduateStudent("saneeya", 59, 77.6);
        s1.showDetails();
    }
}*/



abstract class Student {
    private String name;
    private int rollNo;
    private double marks;

    public Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    void showDetails() {
        System.out.println("Name: " + getName());
        System.out.println("Roll No: " + getRollNo());
        System.out.println("Marks: " + getMarks());
    }

    // Method Overloading
    void showDetails(String message) {
        System.out.println(message);
        showDetails();
    }

    void calculateGrade() {
        if (marks >= 90) {
            System.out.println("A Grade");
        } else if (marks >= 75) {
            System.out.println("B Grade");
        } else if (marks >= 50) {
            System.out.println("C Grade");
        } else {
            System.out.println("Failed");
        }
    }

    // Abstraction
    abstract String getStudentType();

    // Inner Class
    class Result {
        void displayResult() {
            System.out.print("Student Grade: ");
            calculateGrade();
        }
    }
}

// Inheritance
class GraduateStudent extends Student {

    public GraduateStudent(String name, int rollNo, double marks) {
        super(name, rollNo, marks);
    }

    // Method Overriding
    @Override
    void showDetails() {
        System.out.println("Graduate Student Details");
        super.showDetails();
    }

    // Implementing Abstract Method
    @Override
    String getStudentType() {
        return "Graduate Student";
    }
}

// Main Class
class Main {
    public static void main(String[] args) {

        // Runtime Polymorphism
        Student s1 = new GraduateStudent("Saneeya", 59, 77.6);

        s1.showDetails();

        // Method Overloading
        s1.showDetails("Student Information:");

        // Abstraction
        System.out.println(s1.getStudentType());

        // Inner Class Object
        Student.Result r1 = s1.new Result();
        r1.displayResult();
    }
}

