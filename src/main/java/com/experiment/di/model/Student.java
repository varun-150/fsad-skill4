package com.experiment.di.model;

public class Student {

    private String studentId;
    private String name;
    private String course;
    private int    year;

    public Student() {
        System.out.println("  [Spring] Student() — no-arg constructor called.");
    }

    public Student(String studentId, String name, String course, int year) {
        System.out.println("  [Spring] Student(args) — all-args constructor called.");
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    public void setStudentId(String studentId) {
        System.out.println("  [Spring] setStudentId() called → " + studentId);
        this.studentId = studentId;
    }

    public void setName(String name) {
        System.out.println("  [Spring] setName() called → " + name);
        this.name = name;
    }

    public void setCourse(String course) {
        System.out.println("  [Spring] setCourse() called → " + course);
        this.course = course;
    }

    public void setYear(int year) {
        System.out.println("  [Spring] setYear() called → " + year);
        this.year = year;
    }

    public String getStudentId() { return studentId; }
    public String getName()      { return name;      }
    public String getCourse()    { return course;    }
    public int    getYear()      { return year;      }

    public void display() {
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.printf ("  │  Student ID : %-22s │%n", studentId);
        System.out.printf ("  │  Name       : %-22s │%n", name);
        System.out.printf ("  │  Course     : %-22s │%n", course);
        System.out.printf ("  │  Year       : %-22s │%n", "Year " + year);
        System.out.println("  └─────────────────────────────────────┘");
    }

    @Override
    public String toString() {
        return String.format("Student{studentId='%s', name='%s', course='%s', year=%d}",
                studentId, name, course, year);
    }
}
