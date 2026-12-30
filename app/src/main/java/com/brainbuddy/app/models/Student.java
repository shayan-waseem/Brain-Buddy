package com.brainbuddy.app.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Student {
    private final int id;
    private final String name;
    private final String degree;
    private final int semester;
    private final List<String> subjects;
    private final List<String> interests;
    private final String mode;
    private final String availability;
    private final String bio;
    private final String university;

    public Student(int id, String name, String degree, int semester, List<String> subjects,
                   List<String> interests, String mode, String availability, String bio) {
        this(id, name, degree, semester, subjects, interests, mode, availability, bio, "");
    }

    public Student(int id, String name, String degree, int semester, List<String> subjects,
                   List<String> interests, String mode, String availability, String bio,
                   String university) {
        this.id = id;
        this.name = name;
        this.degree = degree;
        this.semester = semester;
        this.subjects = Collections.unmodifiableList(new ArrayList<>(subjects));
        this.interests = Collections.unmodifiableList(new ArrayList<>(interests));
        this.mode = mode;
        this.availability = availability;
        this.bio = bio;
        this.university = university;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDegree() { return degree; }
    public int getSemester() { return semester; }
    public List<String> getSubjects() { return subjects; }
    public List<String> getInterests() { return interests; }
    public String getMode() { return mode; }
    public String getAvailability() { return availability; }
    public String getBio() { return bio; }
    public String getUniversity() { return university; }
}
