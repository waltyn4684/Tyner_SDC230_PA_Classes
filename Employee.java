/********************************************************************
Name: Wallace Tyner
Date: 03/10/2026
Assignment: SDC230 Performance Assessment – Classes

Description:
This Employee class stores employee information including first name,
last name, and monthly salary. It uses private variables with a
constructor, getters, and setters. Salary values are only accepted
if they are greater than or equal to 1000.
********************************************************************/

public class Employee {

    private String firstName;
    private String lastName;
    private double monthlySalary;

    public Employee(String firstName, String lastName, double monthlySalary) {

        this.firstName = firstName;
        this.lastName = lastName;

        if (monthlySalary >= 1000) {
            this.monthlySalary = monthlySalary;
        } else {
            this.monthlySalary = 0.00;
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {

        if (monthlySalary >= 1000) {
            this.monthlySalary = monthlySalary;
        }
    }
}