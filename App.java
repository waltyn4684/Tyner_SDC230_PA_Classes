/********************************************************************
Name: Wallace Tyner
Date: 03/10/2026
Assignment: SDC230 Performance Assessment – Classes

Description:
This application demonstrates how to create Employee objects,
display employee information, and update employee details using
class methods.
********************************************************************/

public class App {

    public static void main(String[] args) {

        System.out.println("Wallace Tyner - Week 1 PA Classes");
        System.out.println();

        Employee emp1 = new Employee("John", "Jones", 0.00);
        Employee emp2 = new Employee("Jane", "Jamison", 2500.00);

        System.out.println("Initial information for each employee");

        System.out.println("Name: " + emp1.getFirstName() + " " + emp1.getLastName());
        System.out.printf("Monthly Salary: $%.2f%n", emp1.getMonthlySalary());

        System.out.println();

        System.out.println("Name: " + emp2.getFirstName() + " " + emp2.getLastName());
        System.out.printf("Monthly Salary: $%.2f%n", emp2.getMonthlySalary());

        emp1.setLastName("Smith");
        emp2.setFirstName("Janey");

        emp1.setMonthlySalary(1500.00);
        emp2.setMonthlySalary(2750.00);

        System.out.println();
        System.out.println("Updated information for each employee");

        System.out.println("Name: " + emp1.getFirstName() + " " + emp1.getLastName());
        System.out.printf("Monthly Salary: $%.2f%n", emp1.getMonthlySalary());

        System.out.println();

        System.out.println("Name: " + emp2.getFirstName() + " " + emp2.getLastName());
        System.out.printf("Monthly Salary: $%.2f%n", emp2.getMonthlySalary());

    }
}