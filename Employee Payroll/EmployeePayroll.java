import java.util.Scanner;


class Employee {

    
    private int empId;
    private String empName;
    private double basicSalary;

    
    public Employee(int empId, String empName, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.basicSalary = basicSalary;
    }

    
    private double calculateHRA() {
        return basicSalary * 0.20;  
    }

    private double calculateDA() {
        return basicSalary * 0.10;   
    }

    private double calculateTA() {
        return basicSalary * 0.05;   
    }

    private double calculatePF() {
        return basicSalary * 0.12;   
    }

  
    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA() + calculateTA();
    }

    
    public double calculateNetSalary() {
        return calculateGrossSalary() - calculatePF();
    }

   
    public void displayPayroll() {
        System.out.println("\n--- Employee Payroll Details ---");
        System.out.println("Employee ID        : " + empId);
        System.out.println("Employee Name      : " + empName);
        System.out.println("Basic Salary       : " + basicSalary);
        System.out.println("HRA (20%)          : " + calculateHRA());
        System.out.println("DA (10%)           : " + calculateDA());
        System.out.println("TA (5%)            : " + calculateTA());
        System.out.println("PF Deduction (12%) : " + calculatePF());
        System.out.println("Gross Salary       : " + calculateGrossSalary());
        System.out.println("Net Salary         : " + calculateNetSalary());
    }
}


public class EmployeePayroll {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

       
        Employee emp = new Employee(id, name, salary);

       
        emp.displayPayroll();
    }
}