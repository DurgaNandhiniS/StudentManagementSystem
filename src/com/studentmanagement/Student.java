package com.studentmanagement;

public class Student {
    //student details
    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;

    //parameterized constructor
    public Student(int studentId, String studentName, int age, String department, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }
    //Getters
    public int getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public int getAge(){
        return age;
    }
    public String getDepartment(){
        return department;
    }
    public String getEmail(){
        return email;
    }
    //Setters
    public void setStudentName(String studentName){
        this.studentName = studentName;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public void setEmail(String email){
        this.email= email;
    }
    public void display(){
        System.out.println("Student ID:"+studentId);
        System.out.println("Student Name: "+studentName);
        System.out.println("Age: "+age);
        System.out.println("Department: "+department);
        System.out.println("Email: "+email);
    }

}