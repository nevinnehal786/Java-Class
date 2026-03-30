package javacls;
class Person {
    void showPerson() {
        System.out.println("This is a Person");
    }
}

// Derived class from Person (Multilevel level 1)
class Employee extends Person {
    void showEmployee() {
        System.out.println("This is an Employee");
    }
}

// Interface (Multiple inheritance part)
interface Department {
    void showDepartment();
}

// Another interface
interface Salary {
    void showSalary();
}

// Final class inheriting Employee + Interfaces (Hybrid)
class Manager extends Employee implements Department, Salary {

    public void showDepartment() {
        System.out.println("Department is IT");
    }

    public void showSalary() {
        System.out.println("Salary is 50000");
    }
}

// Main class
public class Test2 {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.showPerson();
        m.showEmployee();
        m.showDepartment();
        m.showSalary();
    }
}