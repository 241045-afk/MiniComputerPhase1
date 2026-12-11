
package com.mycompany.mimicomputerphase1;

public abstract class Person implements Calculate {

    private String name;
    private int ssn;

    public Person(String name, int ssn) {
        this.name = name;
        this.ssn = ssn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSsn() {
        return ssn;
    }

    public void setSsn(int ssn) {
        this.ssn = ssn;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", SSN: " + ssn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Person p = (Person) obj;

        return this.ssn == p.ssn;
    }
}

