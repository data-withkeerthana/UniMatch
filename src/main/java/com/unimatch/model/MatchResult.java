package com.unimatch.model;

/**
 * MatchResult - stores the result of matching a student with a university
 * Contains overall score and individual component scores
 * Implements Comparable for sorting by score
 */
public class MatchResult implements Comparable<MatchResult> {

    private University university;
    private double overallScore;     // 0-100
    private double gpaScore;         // individual GPA match score
    private double testScore;        // test scores match
    private double budgetScore;      // budget fit score
    private double preferenceScore;  // country + course preference score

    public MatchResult() {
    }

    public MatchResult(University university, double overallScore, double gpaScore,
                       double testScore, double budgetScore, double preferenceScore) {
        this.university = university;
        this.overallScore = overallScore;
        this.gpaScore = gpaScore;
        this.testScore = testScore;
        this.budgetScore = budgetScore;
        this.preferenceScore = preferenceScore;
    }

    // getters and setters
    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }

    public double getOverallScore() { return overallScore; }
    public void setOverallScore(double overallScore) { this.overallScore = overallScore; }

    public double getGpaScore() { return gpaScore; }
    public void setGpaScore(double gpaScore) { this.gpaScore = gpaScore; }

    public double getTestScore() { return testScore; }
    public void setTestScore(double testScore) { this.testScore = testScore; }

    public double getBudgetScore() { return budgetScore; }
    public void setBudgetScore(double budgetScore) { this.budgetScore = budgetScore; }

    public double getPreferenceScore() { return preferenceScore; }
    public void setPreferenceScore(double preferenceScore) { this.preferenceScore = preferenceScore; }

    // sort by overall score in descending order (highest first)
    @Override
    public int compareTo(MatchResult other) {
        return Double.compare(other.overallScore, this.overallScore);
    }

    @Override
    public String toString() {
        return "MatchResult{university='" + university.getName() +
               "', score=" + String.format("%.1f", overallScore) + "%}";
    }
}
