package com.unimatch.model;

/**
 * University model class
 * Stores all university details including requirements and stats
 */
public class University {

    private int id;
    private String name;
    private String country;
    private String city;
    private int worldRanking;
    private double gpaRequirement;   // minimum GPA needed
    private int greRequirement;      // minimum GRE score
    private double ieltsRequirement; // minimum IELTS band
    private int toeflRequirement;    // minimum TOEFL score
    private int tuitionFee;          // per year in USD
    private double acceptanceRate;   // percentage (0-100)
    private String courses;          // comma-separated course list
    private boolean scholarshipAvailable;
    private String description;
    private String imageUrl;

    // default constructor
    public University() {
    }

    // full constructor
    public University(int id, String name, String country, String city, int worldRanking,
                      double gpaRequirement, int greRequirement, double ieltsRequirement,
                      int toeflRequirement, int tuitionFee, double acceptanceRate,
                      String courses, boolean scholarshipAvailable, String description,
                      String imageUrl) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.city = city;
        this.worldRanking = worldRanking;
        this.gpaRequirement = gpaRequirement;
        this.greRequirement = greRequirement;
        this.ieltsRequirement = ieltsRequirement;
        this.toeflRequirement = toeflRequirement;
        this.tuitionFee = tuitionFee;
        this.acceptanceRate = acceptanceRate;
        this.courses = courses;
        this.scholarshipAvailable = scholarshipAvailable;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getWorldRanking() { return worldRanking; }
    public void setWorldRanking(int worldRanking) { this.worldRanking = worldRanking; }

    public double getGpaRequirement() { return gpaRequirement; }
    public void setGpaRequirement(double gpaRequirement) { this.gpaRequirement = gpaRequirement; }

    public int getGreRequirement() { return greRequirement; }
    public void setGreRequirement(int greRequirement) { this.greRequirement = greRequirement; }

    public double getIeltsRequirement() { return ieltsRequirement; }
    public void setIeltsRequirement(double ieltsRequirement) { this.ieltsRequirement = ieltsRequirement; }

    public int getToeflRequirement() { return toeflRequirement; }
    public void setToeflRequirement(int toeflRequirement) { this.toeflRequirement = toeflRequirement; }

    public int getTuitionFee() { return tuitionFee; }
    public void setTuitionFee(int tuitionFee) { this.tuitionFee = tuitionFee; }

    public double getAcceptanceRate() { return acceptanceRate; }
    public void setAcceptanceRate(double acceptanceRate) { this.acceptanceRate = acceptanceRate; }

    public String getCourses() { return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public boolean isScholarshipAvailable() { return scholarshipAvailable; }
    public void setScholarshipAvailable(boolean scholarshipAvailable) { this.scholarshipAvailable = scholarshipAvailable; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    // helper method to get courses as array
    public String[] getCourseList() {
        if (courses == null || courses.isEmpty()) {
            return new String[0];
        }
        return courses.split(",");
    }

    // get country flag emoji
    public String getCountryFlag() {
        switch (country) {
            case "USA": return "\uD83C\uDDFA\uD83C\uDDF8";
            case "UK": return "\uD83C\uDDEC\uD83C\uDDE7";
            case "Canada": return "\uD83C\uDDE8\uD83C\uDDE6";
            case "Australia": return "\uD83C\uDDE6\uD83C\uDDFA";
            case "Germany": return "\uD83C\uDDE9\uD83C\uDDEA";
            case "Singapore": return "\uD83C\uDDF8\uD83C\uDDEC";
            case "Ireland": return "\uD83C\uDDEE\uD83C\uDDEA";
            case "Netherlands": return "\uD83C\uDDF3\uD83C\uDDF1";
            default: return "\uD83C\uDF0D";
        }
    }

    @Override
    public String toString() {
        return "University{id=" + id + ", name='" + name + "', country='" + country +
               "', ranking=" + worldRanking + "}";
    }
}
