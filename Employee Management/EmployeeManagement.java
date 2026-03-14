import java.util.*;

abstract class Employee {
    private int id;
    private String name;
    private String dept;
    private double salary;

    public Employee(int id, String name, String dept, double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getSalary() { return salary; }

    public abstract void displayDetails();
}

class ContractEmployee extends Employee {
    public ContractEmployee(int id, String name, String dept, double salary) {
        super(id, name, dept, salary);
    }

    public void displayDetails() {
        System.out.println("Contract → " + getId() + " " + getName()
                + " " + getDept() + " " + getSalary());
    }
}

class PermanentEmployee extends Employee {
    public PermanentEmployee(int id, String name, String dept, double salary) {
        super(id, name, dept, salary);
    }

    public void displayDetails() {
        System.out.println("Permanent → " + getId() + " " + getName()
                + " " + getDept() + " " + getSalary());
    }
}

public class EmployeeManagement {

    static ContractEmployee[] contractArr = new ContractEmployee[5];
    static PermanentEmployee[] permanentArr = new PermanentEmployee[5];

    static int cCount = 0;
    static int pCount = 0;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Contract  2.Add Permanent  3.Show Contract  4.Show Permanent  5.Exit");
            int choice = s.nextInt();

            switch (choice) {

                case 1: // Contract
                    System.out.print("ID: ");
                    int id = s.nextInt();
                    s.nextLine();

                    System.out.print("Name: ");
                    String name = s.nextLine();

                    System.out.print("Dept: ");
                    String dept = s.nextLine();

                    System.out.print("Salary: ");
                    double salary = s.nextDouble();

                    contractArr[cCount++] =
                            new ContractEmployee(id, name, dept, salary);

                    System.out.println("Contract employee stored");
                    break;

                case 2: // Permanent
                    System.out.print("ID: ");
                    int pid = s.nextInt();
                    s.nextLine();

                    System.out.print("Name: ");
                    String pname = s.nextLine();

                    System.out.print("Dept: ");
                    String pdept = s.nextLine();

                    System.out.print("Salary: ");
                    double psalary = s.nextDouble();

                    permanentArr[pCount++] =
                            new PermanentEmployee(pid, pname, pdept, psalary);

                    System.out.println("Permanent employee stored");
                    break;

                case 3: // Show Contract
                    System.out.println("\n--- Contract Employees ---");
                    for (int i = 0; i < cCount; i++) {
                        contractArr[i].displayDetails();
                    }
                    break;

                case 4: // Show Permanent
                    System.out.println("\n--- Permanent Employees ---");
                    for (int i = 0; i < pCount; i++) {
                        permanentArr[i].displayDetails();
                    }
                    break;

                case 5:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
