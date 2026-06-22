package com.unimatch.model;

/**
 * Student model class
 * Represents a student profile with academic details and preferences
 */
public class Student {

    private int id;
    private String name;
    private String email;
    private String password;
    private double gpa;          // 0.0 - 4.0 scale
    private int greScore;        // 260 - 340
    private int gmatScore;       // 200 - 800
    private double ieltsScore;   // 0.0 - 9.0
    private int toeflScore;      // 0 - 120
    private int budget;          // annual budget in USD
    private String preferredCountry;
    private String preferredCourse;
    private int workExperience;  // in months
    private String createdAt;

    // default constructor
    public Student() {
    }

    // constructor for registration
    public Student(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // full constructor
    public Student(int id, String name, String email, String password, double gpa,
                   int greScore, int gmatScore, double ieltsScore, int toeflScore,
                   int budget, String preferredCountry, String preferredCourse,
                   int workExperience) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.gpa = gpa;
        this.greScore = greScore;
        this.gmatScore = gmatScore;
        this.ieltsScore = ieltsScore;
        this.toeflScore = toeflScore;
        this.budget = budget;
        this.preferredCountry = preferredCountry;
        this.preferredCourse = preferredCourse;
        this.workExperience = workExperience;
    }

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public int getGreScore() { return greScore; }
    public void setGreScore(int greScore) { this.greScore = greScore; }

    public int getGmatScore() { return gmatScore; }
    public void setGmatScore(int gmatScore) { this.gmatScore = gmatScore; }

    public double getIeltsScore() { return ieltsScore; }
    public void setIeltsScore(double ieltsScore) { this.ieltsScore = ieltsScore; }

    public int getToeflScore() { return toeflScore; }
    public void setToeflScore(int toeflScore) { this.toeflScore = toeflScore; }

    public int getBudget() { return budget; }
    public void setBudget(int budget) { this.budget = budget; }

    public String getPreferredCountry() { return preferredCountry; }
    public void setPreferredCountry(String preferredCountry) { this.preferredCountry = preferredCountry; }

    public String getPreferredCourse() { return preferredCourse; }
    public void setPreferredCourse(String preferredCourse) { this.preferredCourse = preferredCourse; }

    public int getWorkExperience() { return workExperience; }
    public void setWorkExperience(int workExperience) { this.workExperience = workExperience; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', email='" + email +
               "', gpa=" + gpa + ", preferredCountry='" + preferredCountry + "'}";
    }
}
