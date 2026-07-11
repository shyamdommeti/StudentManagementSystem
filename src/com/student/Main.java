package com.student;

import java.util.Scanner;

public class Main {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    StudentDAO dao = new StudentDAO();
    while (true) {
        System.out.println("===== Student Management System =====");
        System.out.println("1.Add Student");
        System.out.println("2.Search Student");
        System.out.println("3.View All Students");
        System.out.println("4.Update Student");
        System.out.println("5.Delete Student");
        System.out.println("6.Exit");
        System.out.print("Enter Choice:");
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Course: ");
                String course = sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();
                Student student = new Student(name, age, course, email);
                dao.addStudent(student);
                break;
            case 2:
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                dao.searchStudent(id);
                break;
            case 3:
                dao.viewStudents();
                break;
            case 4:
                System.out.print("Enter ID: ");
                int updateId = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String updateName = sc.nextLine();
                System.out.print("Enter Age: ");
                int updateAge = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Course: ");
                String updatecourse = sc.nextLine();
                System.out.print("Enter Email: ");
                String updateEmail = sc.nextLine();
                Student updateStudent = new Student(updateId, updateName, updateAge, updatecourse, updateEmail);
                dao.updateStudent(updateStudent);
                break;
            case 5:
                System.out.print("Enter Student ID: ");
                int deleteID = sc.nextInt();
                sc.nextLine();
                dao.deleteStudent(deleteID);
                break;
            case 6:
                System.out.println("Thank You!");
                sc.close();
                return;
            default:
                System.out.println("Invalid Choice");
        }
    }
    }
}

