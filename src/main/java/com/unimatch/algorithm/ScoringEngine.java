package com.unimatch.algorithm;

import com.unimatch.model.Student;
import com.unimatch.model.University;
import com.unimatch.model.MatchResult;

/**
 * AI Scoring Engine - calculates how well a student matches with a university
 * 
 * Uses Multi-Criteria Decision Analysis (MCDA) with weighted scoring:
 * - GPA Match: 25% weight
 * - Test Scores: 20% weight
 * - Budget Fit: 20% weight
 * - Country Preference: 15% weight
 * - Course Match: 15% weight
 * - Ranking Factor: 5% weight
 * 
 * Also implements Cosine Similarity for profile vector matching
 */
public class ScoringEngine {

    // weight constants for each factor
    private static final double GPA_WEIGHT = 0.25;
    private static final double TEST_WEIGHT = 0.20;
    private static final double BUDGET_WEIGHT = 0.20;
    private static final double COUNTRY_WEIGHT = 0.15;
    private static final double COURSE_WEIGHT = 0.15;
    private static final double RANKING_WEIGHT = 0.05;

    /**
     * Main method - calculate match score between a student and university
     * Returns a MatchResult with overall and component scores
     */
    public MatchResult calculateMatch(Student student, University university) {
        // calculate individual scores
        double gpaScore = calculateGPAScore(student.getGpa(), university.getGpaRequirement());
        double testScore = calculateTestScore(student, university);
        double budgetScore = calculateBudgetScore(student.getBudget(), university.getTuitionFee());
        double countryScore = calculateCountryScore(student.getPreferredCountry(), university.getCountry());
        double courseScore = calculateCourseScore(student.getPreferredCourse(), university.getCourses());
        double rankingScore = calculateRankingScore(university.getWorldRanking());

        // calculate weighted overall score
        double overallScore = (gpaScore * GPA_WEIGHT) +
                              (testScore * TEST_WEIGHT) +
                              (budgetScore * BUDGET_WEIGHT) +
                              (countryScore * COUNTRY_WEIGHT) +
                              (courseScore * COURSE_WEIGHT) +
                              (rankingScore * RANKING_WEIGHT);

        // preference score is combination of country and course
        double preferenceScore = (countryScore + courseScore) / 2.0;

        // apply cosine similarity as a bonus factor (up to 5% boost)
        double cosineSim = calculateCosineSimilarity(student, university);
        overallScore = overallScore + (cosineSim * 5.0);

        // cap at 100
        overallScore = Math.min(overallScore, 100.0);

        // round to 1 decimal place
        overallScore = Math.round(overallScore * 10.0) / 10.0;
        gpaScore = Math.round(gpaScore * 10.0) / 10.0;
        testScore = Math.round(testScore * 10.0) / 10.0;
        budgetScore = Math.round(budgetScore * 10.0) / 10.0;
        preferenceScore = Math.round(preferenceScore * 10.0) / 10.0;

        return new MatchResult(university, overallScore, gpaScore, testScore, budgetScore, preferenceScore);
    }

    /**
     * GPA Score: how well student's GPA meets university requirement
     * If GPA >= requirement: high score with bonus for exceeding
     * If GPA < requirement: proportional score
     */
    public double calculateGPAScore(double studentGPA, double requiredGPA) {
        if (requiredGPA <= 0) return 70.0; // no requirement listed

        if (studentGPA >= requiredGPA) {
            // meets requirement - base 85 + bonus for exceeding
            double excess = studentGPA - requiredGPA;
            double bonus = Math.min(excess * 30, 15); // up to 15 bonus points
            return Math.min(85.0 + bonus, 100.0);
        } else {
            // below requirement - proportional score
            double ratio = studentGPA / requiredGPA;
            return ratio * 80.0; // max 80 if just below
        }
    }

    /**
     * Test Score: average match across GRE, GMAT, IELTS, TOEFL
     * Only considers tests the student has taken (score > 0)
     */
    public double calculateTestScore(Student student, University university) {
        double totalScore = 0;
        int count = 0;

        // GRE score comparison
        if (student.getGreScore() > 0 && university.getGreRequirement() > 0) {
            double greRatio = (double) student.getGreScore() / university.getGreRequirement();
            totalScore += Math.min(greRatio * 85, 100);
            count++;
        }

        // GMAT score comparison
        if (student.getGmatScore() > 0) {
            // normalize GMAT to a 0-100 scale (200-800 range)
            double gmatNorm = (double)(student.getGmatScore() - 200) / 600.0 * 100;
            totalScore += gmatNorm;
            count++;
        }

        // IELTS comparison
        if (student.getIeltsScore() > 0 && university.getIeltsRequirement() > 0) {
            double ieltsRatio = student.getIeltsScore() / university.getIeltsRequirement();
            totalScore += Math.min(ieltsRatio * 85, 100);
            count++;
        }

        // TOEFL comparison
        if (student.getToeflScore() > 0 && university.getToeflRequirement() > 0) {
            double toeflRatio = (double) student.getToeflScore() / university.getToeflRequirement();
            totalScore += Math.min(toeflRatio * 85, 100);
            count++;
        }

        if (count == 0) return 50.0; // no test scores available, neutral score

        return totalScore / count;
    }

    /**
     * Budget Score: how well tuition fits within student's budget
     * Perfect fit = 100, gradually decreases as tuition exceeds budget
     */
    public double calculateBudgetScore(int budget, int tuition) {
        if (budget <= 0) return 50.0; // budget not specified
        if (tuition <= 0) return 80.0; // tuition not listed

        if (tuition <= budget) {
            // within budget - great!
            double savings = (double)(budget - tuition) / budget;
            return 85.0 + (savings * 15.0); // bonus for being under budget
        } else {
            // over budget - score decreases proportionally
            double overRatio = (double)(tuition - budget) / budget;
            double score = 80.0 - (overRatio * 100);
            return Math.max(score, 10.0); // minimum 10
        }
    }

    /**
     * Country Preference: 100 if matches, 40 if not (still possible to apply)
     */
    public double calculateCountryScore(String preferred, String uniCountry) {
        if (preferred == null || preferred.isEmpty()) return 60.0; // no preference
        if (preferred.equalsIgnoreCase(uniCountry)) return 100.0;
        return 40.0; // different country
    }

    /**
     * Course Match: check if preferred course exists in university's course list
     * Uses case-insensitive partial matching
     */
    public double calculateCourseScore(String preferredCourse, String uniCourses) {
        if (preferredCourse == null || preferredCourse.isEmpty()) return 60.0;
        if (uniCourses == null || uniCourses.isEmpty()) return 30.0;

        String preferred = preferredCourse.toLowerCase().trim();
        String[] courses = uniCourses.toLowerCase().split(",");

        for (String course : courses) {
            String trimmed = course.trim();
            // exact match
            if (trimmed.equals(preferred)) return 100.0;
            // partial match (e.g., "data science" in "data science and analytics")
            if (trimmed.contains(preferred) || preferred.contains(trimmed)) return 85.0;
        }

        // check for keyword match (e.g., "AI" matches "Artificial Intelligence")
        String[] keywords = preferred.split("\\s+");
        for (String course : courses) {
            for (String keyword : keywords) {
                if (keyword.length() > 2 && course.trim().contains(keyword)) {
                    return 65.0;
                }
            }
        }

        return 30.0; // no match found
    }

    /**
     * Ranking Score: inverse relationship - higher ranked = higher score
     * Top 10 = 95-100, Top 50 = 80-95, Top 100 = 60-80, etc.
     */
    public double calculateRankingScore(int worldRanking) {
        if (worldRanking <= 0) return 50.0;

        if (worldRanking <= 10) return 95 + (10 - worldRanking) * 0.5;
        if (worldRanking <= 50) return 80 + (50 - worldRanking) * 0.375;
        if (worldRanking <= 100) return 60 + (100 - worldRanking) * 0.4;
        if (worldRanking <= 200) return 40 + (200 - worldRanking) * 0.2;
        return Math.max(20, 40 - (worldRanking - 200) * 0.05);
    }

    /**
     * Cosine Similarity - compares student profile vector with university requirement vector
     * 
     * Creates normalized vectors from:
     * Student: [gpa/4.0, greScore/340, ieltsScore/9.0, toeflScore/120, budget/70000]
     * University: [gpaReq/4.0, greReq/340, ieltsReq/9.0, toeflReq/120, tuition/70000]
     * 
     * Formula: cos(θ) = (A·B) / (||A|| × ||B||)
     * Returns value between 0 and 1
     */
    private double calculateCosineSimilarity(Student student, University university) {
        // build normalized vectors
        double[] studentVector = {
            student.getGpa() / 4.0,
            student.getGreScore() / 340.0,
            student.getIeltsScore() / 9.0,
            student.getToeflScore() / 120.0,
            student.getBudget() / 70000.0
        };

        double[] uniVector = {
            university.getGpaRequirement() / 4.0,
            university.getGreRequirement() / 340.0,
            university.getIeltsRequirement() / 9.0,
            university.getToeflRequirement() / 120.0,
            university.getTuitionFee() / 70000.0
        };

        return cosineSimilarity(studentVector, uniVector);
    }

    /**
     * Generic cosine similarity between two vectors
     * cos(θ) = (A·B) / (||A|| × ||B||)
     * Time complexity: O(d) where d is vector dimension
     */
    public double cosineSimilarity(double[] vectorA, double[] vectorB) {
        if (vectorA.length != vectorB.length) return 0;

        double dotProduct = 0.0;
        double magnitudeA = 0.0;
        double magnitudeB = 0.0;

        for (int i = 0; i < vectorA.length; i++) {
            dotProduct += vectorA[i] * vectorB[i];
            magnitudeA += vectorA[i] * vectorA[i];
            magnitudeB += vectorB[i] * vectorB[i];
        }

        magnitudeA = Math.sqrt(magnitudeA);
        magnitudeB = Math.sqrt(magnitudeB);

        // avoid division by zero
        if (magnitudeA == 0 || magnitudeB == 0) return 0;

        return dotProduct / (magnitudeA * magnitudeB);
    }
}
