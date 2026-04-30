package employmentmanagement;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        
        Employee[] employees = new Employee[3];
        
        employees[0] = new FullTimeEmployee("Kendra", 50000, new Date());
        employees[1] = new PartTimeEmployee("Suzy", 30000, new Date());
        employees[2] = new ContractEmployee("Bob", 40000, new Date());
        
        for (Employee emp : employees) {
            
            emp.work();
            
            AbstractEmployee ae = (AbstractEmployee) emp; // type casting
            
            System.out.println("Bonus: " + ae.calculateBonus());
            ae.displayInfo();
            
            System.out.println("-----------------------");
        }
    }
}
enum EmployeeType {
    FULL_TIME,
    PART_TIME,
    CONTRACT
}

     interface Employee {
         void work();
     }

abstract class AbstractEmployee implements Employee {
    protected String name;
    protected double salary;
    protected Date hireDate;
    
    public AbstractEmployee(String name, double salary, Date hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }
    
    public abstract double calculateBonus();
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("hireDate: " + hireDate);
    }
}

class FullTimeEmployee extends AbstractEmployee {
    
    public FullTimeEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate);
    }
    
    @Override
    public void work() {
        System.out.println(name + " is working full-time.");
    }
    
    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }
}

class PartTimeEmployee extends AbstractEmployee {
    
    public PartTimeEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate);
    }
    
    @Override
    public void work() {
        System.out.println(name + " is working part-time.");
    }
    
    @Override
    public double calculateBonus() {
        return salary * 0.05;
    }
}

class ContractEmployee extends AbstractEmployee {
    
    public ContractEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate);
    }
    
    @Override
    public void work() {
        System.out.println(name + " is working on a contract.");
    }
    
    @Override
    public double calculateBonus() {
        return salary * 0.08;
    }
}
