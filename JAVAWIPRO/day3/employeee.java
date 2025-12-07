///Create an Employee class with the following:
//name, salary, department, and create multiple constructors.

public class employeee {
    String name;
    double salary;
    String dept;

    public employeee(String name){
        
        this.name ="default";
        this.salary = 33000;
        this.dept = "AIML";
        System.out.println("this constructor is called");

    }
    public employeee(String n, double s, String d){
        this.name = n;
        this.salary = s;
        this.dept = d;

    }
    void info(){
        System.out.println("NAME: " + name);
        System.out.println("SALARY: " + salary);
        System.out.println("DEPT: " + dept);
    }

    public static void main(String[] args) {

        employeee e1 = new employeee("xyz", 40000, "ECE");
        employeee e2 = new employeee("abc",45000, "CSE");
        employeee e3 = new employeee("aaaa");
        e1.info();
        e2.info();
        e3.info();
    }
}
