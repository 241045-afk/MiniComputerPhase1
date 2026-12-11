
package com.mycompany.mimicomputerphase1;

public class Student extends Person {

    private int id;
    private double mark1;
    private double mark2;

    public Student(String name, int ssn, int id,
                   double mark1, double mark2) {

        super(name, ssn);

        this.id = id;
        this.mark1 = mark1;
        this.mark2 = mark2;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public double calc() {
        return (mark1 + mark2) / 2;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", ID: " + id
                + ", Average: " + calc();
    }
}
