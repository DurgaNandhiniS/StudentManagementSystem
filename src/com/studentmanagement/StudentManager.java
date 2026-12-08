package com.studentmanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;



public class StudentManager {
    private static class ActionRecord {
        final String type; // "ADD" or "DELETE"
        final Student student;

        ActionRecord(String type, Student student) {
            this.type = type;
            this.student = student;
        }
    }

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();
    private Stack<ActionRecord> undoStack = new Stack<>();
    private Queue<Student> verificationQueue = new LinkedList<>();

    public boolean addStudent(Student student) {
        return addStudent(student, true);
    }

    private boolean addStudent(Student student, boolean recordUndo) {
        int id = student.getStudentId();
        if (studentMap.containsKey(id)) {
            System.out.println("Student ID " + id + " already exists.");
            return false;
        }
        studentMap.put(id, student);
        students.add(student);
        if (recordUndo) {
            undoStack.push(new ActionRecord("ADD", student));
        }
        return true;
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            student.display();
            System.out.println("--------------------------------");
        }
    }

    public Student findStudentById(int id) {
        return studentMap.get(id);
    }

    public boolean updateStudent(int id, String newName, int newAge, String newDepartment, String newEmail) {
        Student existing = studentMap.get(id);
        if (existing == null) {
            System.out.println("No student found with ID: " + id);
            return false;
        }
        existing.setStudentName(newName);
        existing.setAge(newAge);
        existing.setDepartment(newDepartment);
        existing.setEmail(newEmail);
        System.out.println("Student ID " + id + " updated successfully.");
        return true;
    }

    public boolean deleteStudentById(int id) {
        Student removed = studentMap.remove(id);
        if (removed == null) {
            System.out.println("No student found with ID: " + id);
            return false;
        }
        students.removeIf(s -> s.getStudentId() == id);
        undoStack.push(new ActionRecord("DELETE", removed));
        System.out.println("Student ID " + id + " deleted successfully.");
        return true;
    }

    public void undoLastAction() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        ActionRecord last = undoStack.pop();
        if ("ADD".equals(last.type)) {
            int id = last.student.getStudentId();
            studentMap.remove(id);
            students.removeIf(s -> s.getStudentId() == id);
            System.out.println("Undid ADD for Student ID: " + id);
        } else if ("DELETE".equals(last.type)) {
            studentMap.put(last.student.getStudentId(), last.student);
            students.add(last.student);
            System.out.println("Undid DELETE for Student ID: " + last.student.getStudentId());
        }
    }

    public void enqueueStudentForVerification(int id) {
        Student s = studentMap.get(id);
        if (s == null) {
            System.out.println("No student found with ID: " + id);
            return;
        }
        verificationQueue.offer(s);
        System.out.println("Added Student ID " + id + " to verification queue. Queue size: " + verificationQueue.size());
    }

    public void processNextVerification() {
        if (verificationQueue.isEmpty()) {
            System.out.println("Verification queue is empty.");
            return;
        }
        Student next = verificationQueue.poll();
        System.out.println("Processing verification for:");
        next.display();
    }

    public void saveToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Student s : students) {
                writer.write(
                        s.getStudentId() + "," +
                                s.getStudentName().replace(",", " ") + "," +
                                s.getAge() + "," +
                                s.getDepartment().replace(",", " ") + "," +
                                s.getEmail().replace(",", " ")
                );
                writer.newLine();
            }
            System.out.println("Saved " + students.size() + " students to " + filePath);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void loadFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int loadedCount = 0;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String dept = parts[3].trim();
                    String email = parts[4].trim();
                    if (addStudent(new Student(id, name, age, dept, email), false)) {
                        loadedCount++;
                    }
                }
            }
            System.out.println("Loaded " + loadedCount + " students from " + filePath);
        } catch (IOException e) {
            System.out.println("No existing file to load yet (" + filePath + ").");
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number in file: " + e.getMessage());
        }
    }

    public int getStudentCount() {
        return students.size();
    }
    public void filterByDepartment(String department) {
        List<Student> matches = students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department.trim()))
                .collect(Collectors.toList());

        if (matches.isEmpty()) {
            System.out.println("No students found in department: " + department);
            return;
        }
        System.out.println("Found " + matches.size() + " student(s) in " + department + ":");
        matches.forEach(s -> {
            s.display();
            System.out.println("--------------------------------");
        });
    }

    public void viewSortedByName() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.stream()
                .sorted(Comparator.comparing(Student::getStudentName, String.CASE_INSENSITIVE_ORDER))
                .forEach(s -> {
                    s.display();
                    System.out.println("--------------------------------");
                });
    }

    public void viewSortedById() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.stream()
                .sorted(Comparator.comparingInt(Student::getStudentId))
                .forEach(s -> {
                    s.display();
                    System.out.println("--------------------------------");
                });
    }
}
