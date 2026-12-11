
package com.test;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n........ STUDENT MANAGEMENT SYSTEM ........");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            // 1. Add Student
            case 1:

                System.out.print("Enter SID: ");
                int sid = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                System.out.print("Enter Fees: ");
                double fees = sc.nextDouble();

                sc.nextLine();

                System.out.print("Enter City: ");
                String city = sc.nextLine();

                StudentInsertOperations.insertStudent(
                        sid, name, email, course, fees, city);

                break;


            // 2. Display All Students
            case 2:

                StudentSelectOperations.displayAllStudents();

                break;


            // 3. Search Student By ID
            case 3:

                System.out.print("Enter Student ID: ");
                int searchId = sc.nextInt();

                StudentSelectOperations.displayStudentById(searchId);

                break;


            // 4. Update Student Details
            case 4:

                System.out.println("1. Update Name");
                System.out.println("2. Update Fees");
                System.out.println("3. Update City");

                System.out.print("Enter update choice: ");
                int updateChoice = sc.nextInt();

                System.out.print("Enter Student ID: ");
                int updateId = sc.nextInt();

                sc.nextLine();

                switch (updateChoice) {

                case 1:

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    StudentUpdateOperations.updateStudentName(
                            updateId, newName);

                    break;


                case 2:

                    System.out.print("Enter New Fees: ");
                    double newFees = sc.nextDouble();

                    sc.nextLine();

                    StudentUpdateOperations.updateStudentFees(
                            updateId, newFees);

                    break;


                case 3:

                    System.out.print("Enter New City: ");
                    String newCity = sc.nextLine();

                    StudentUpdateOperations.updateStudentCity(
                            updateId, newCity);

                    break;


                default:

                    System.out.println("Invalid update choice!");

                }

                break;


            // 5. Delete Student
            case 5:

                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();

                StudentDeleteOperations.deleteStudentById(deleteId);

                break;


            // 0. Exit
            case 0:

                System.out.println("Thank you! Application closed.");

                break;


            default:

                System.out.println("Invalid choice! Try again.");

            }

        } while (choice != 0);

        sc.close();

    }

}
