package org.school.model;

public class Teacher extends Person {
    private final Subject subject;

    public Teacher(String first, String last, Subject subject) {
        super(first, last);
        this.subject = subject;
    }

    @Override
    public String present() {
        return "Hi, I'm "+ firstName() + lastName() + " I teach  " + subject;
    }
}