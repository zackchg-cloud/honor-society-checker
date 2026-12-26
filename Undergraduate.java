/**
 * Author: Zachary Gunn
 * Project: Honor Society Checker
 * Date: 2026
 * Description: Represents an undergraduate student with a class year.
 */

public class Undergraduate extends Student {

    private String year;

    public Undergraduate(String name, int creditHours, int qualityPoints, String year) {
        super(name, creditHours, qualityPoints);
        this.year = year;
    }

    @Override
    public boolean eligibleForHonorSociety() {
        boolean upperClass = year.equalsIgnoreCase("Junior") ||
                             year.equalsIgnoreCase("Senior");

        return upperClass && super.eligibleForHonorSociety();
    }

    @Override
    public String toString() {
        return super.toString() + " " + year.toUpperCase();
    }
}