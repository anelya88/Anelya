package model;

import interfaces.IStudy;

public final class Student extends Human implements IStudy {

    private final String studentId;

    public Student(int age, String name, String email, String studentId) {
        super(age, name, email);
        this.studentId = studentId;
    }

    @Override
    public String getStatus() {
        return "I am a student";
    }

    @Override
    public void study() {
        System.out.println("Student is studying");
    }

    @Override
    public String getStudentId() {
        return studentId;
    }

    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }
}
