
package com.mycompany.mimicomputerphase1;

public class Employee extends Person {

    private int empId;
    private double salary;
    private double tax;

    public Employee(String name, int ssn, int empId,
                    double salary, double tax) {

        super(name, ssn);

        this.empId = empId;
        this.salary = salary;
        this.tax = tax;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    @Override
    public double calc() {
        return salary - (salary * tax / 100);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Employee ID: " + empId
                + ", Net Salary: " + calc();
    }
}

