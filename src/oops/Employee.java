package oops;

public class Employee {

    int empId;
    String empName;
    double salary;

    void displayEmployee() {

        System.out.println("Employee ID : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Salary : " + salary);
    }

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.empId = 1001;
        employee.empName = "Rahul";
        employee.salary = 45000;

        employee.displayEmployee();
    }
}
