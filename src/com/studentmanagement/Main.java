package com.studentmanagement;

import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "students.csv";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.loadFromFile(FILE_NAME);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find Student by ID");
            System.out.println("4. Update Student by ID");
            System.out.println("5. Delete Student by ID");
            System.out.println("6. Generate Sample Students (e.g., 5000)");
            System.out.println("7. Save & Exit");
            System.out.println("8. Undo Last Action");
            System.out.println("9. Add Student to Verification Queue");
            System.out.println("10. Process Next Verification");
            System.out.print("Choose an option: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = readInt(scanner);

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = readInt(scanner);

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    manager.addStudent(new Student(id, name, age, dept, email));
                    break;

                case 2:
                    manager.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = readInt(scanner);
                    Student found = manager.findStudentById(searchId);
                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = readInt(scanner);

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = readInt(scanner);

                    System.out.print("Enter New Department: ");
                    String newDept = scanner.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();

                    manager.updateStudent(updateId, newName, newAge, newDept, newEmail);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = readInt(scanner);
                    manager.deleteStudentById(deleteId);
                    break;

                case 6:
                    System.out.print("How many sample students to generate? ");
                    int count = readInt(scanner);
                    for (int i = 1; i <= count; i++) {
                        Student s = new Student(
                                1000 + i,
                                "Student_" + i,
                                18 + (i % 5),
                                (i % 2 == 0) ? "CSE" : "ECE",
                                "student" + i + "@college.edu"
                        );
                        manager.addStudent(s);
                    }
                    System.out.println("Total students now: " + manager.getStudentCount());
                    break;

                case 7:
                    manager.saveToFile(FILE_NAME);
                    running = false;
                    System.out.println("Exiting...");
                    break;

                case 8:
                    manager.undoLastAction();
                    break;

                case 9:
                    System.out.print("Enter Student ID to queue: ");
                    int queueId = readInt(scanner);
                    manager.enqueueStudentForVerification(queueId);
                    break;

                case 10:
                    manager.processNextVerification();
                    break;
                case 11:
                    System.out.print("Enter Department to filter (e.g., CSE, ECE): ");
                    String filterDept = scanner.nextLine();
                    manager.filterByDepartment(filterDept);
                    break;

                case 12:
                    manager.viewSortedByName();
                    break;

                case 13:
                    manager.viewSortedById();
                    break;

                default:
                    System.out.println("Invalid option. Try 1 to 10.");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}