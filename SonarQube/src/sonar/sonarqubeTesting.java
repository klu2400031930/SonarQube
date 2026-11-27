package sonar;

public class sonarqubeTesting {

    public static void main(String[] args) {

        // Employee 1 Details
        String n1 = "Rahul";
        int id1 = 101;
        String d1 = "Developer";

        double a1 = 25000;
        double b1 = 5000;
        double c1 = 2000;

        // Employee 2 Details
        String n2 = "Priya";
        int id2 = 102;
        String d2 = "Tester";

        double a2 = 30000;
        double b2 = 6000;
        double c2 = 3000;

        // Unused Variable
        double unused = 1000;

        // Salary Calculation
        double s1 = a1 + b1 - c1;
        double s2 = a2 + b2 - c2;

        // Display Employee 1 Details
        System.out.println("Employee 1 Details");
        System.out.println("Name: " + n1);
        System.out.println("ID: " + id1);
        System.out.println("Department: " + d1);
        System.out.println("Basic Salary: " + a1);
        System.out.println("Bonus: " + b1);
        System.out.println("Deduction: " + c1);
        System.out.println("Net Salary: " + s1);

        // Display Employee 2 Details
        System.out.println("\nEmployee 2 Details");
        System.out.println("Name: " + n2);
        System.out.println("ID: " + id2);
        System.out.println("Department: " + d2);
        System.out.println("Basic Salary: " + a2);
        System.out.println("Bonus: " + b2);
        System.out.println("Deduction: " + c2);
        System.out.println("Net Salary: " + s2);

        // Repeated Salary Calculation
        double s3 = a1 + b1 - c1;

        System.out.println("\nRepeated Salary: " + s3);
    }
}