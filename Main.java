package com.mycompany.mimicomputerphase1;
public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Ahmad", 1234, 1, 80, 90);

        Employee e1 = new Employee("Sara", 5678, 101, 3000, 10);

        System.out.println("Student Information:");
        System.out.println(s1);

        System.out.println("-------------------");

        System.out.println("Employee Information:");
        System.out.println(e1);

    }
}

