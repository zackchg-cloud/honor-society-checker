/**
 * Author: Zachary Gunn
 * Project: Honor Society Checker
 * Date: 2026
 * Description: Superclass representing a student with name, credit hours,
 *              quality points, and GPA threshold logic.
 */

public class Student {

    private String name;
    private int creditHours;
    private int qualityPoints;
    private static double gpaThreshold;

    public Student(String name, int creditHours, int qualityPoints) {
        this.name = name;
        this.creditHours = creditHours;
        this.qualityPoints = qualityPoints;
    }

    public double gpa() {
        return (double) qualityPoints / creditHours;
    }

    public boolean eligibleForHonorSociety() {
        return gpa() > gpaThreshold;
    }

    public static void setGpaThreshold(double threshold) {
        gpaThreshold = threshold;
    }

    @Override
    public String toString() {
        return "Name: " + name + " GPA " + String.format("%.2f", gpa());
    }
}