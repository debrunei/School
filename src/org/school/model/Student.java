package org.school.model;

public class Student extends Person {
    private final Gradelevel gradeLevel;

    public Student(String first, String last, Gradelevel gradeLevel) {
        super(first, last);
        this.gradeLevel = gradeLevel;
    }

    @Override
    public String present() {
        return "Hi, I'm "+ firstName() + lastName() + " my grade level is " + gradeLevel;
    }
}