package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Alice", 85.5);
        Student s2 = new Student(2, "Bob", 92.0);
        Student s3 = new Student(3, "Charlie", 78.3);

        // Display student info
        System.out.println("=== Student Details ===");
        s1.display();
        s2.display();
        s3.display();

    }
}