/**
 * Author: Zachary Gunn
 * Project: Honor Society Checker
 * Date: 2026
 * Description: Represents a graduate student with degree type.
 */

public class Graduate extends Student {

    private String degree;

    public Graduate(String name, int creditHours, int qualityPoints, String degree) {
        super(name, creditHours, qualityPoints);
        this.degree = degree;
    }


    @Override
    public boolean eligibleForHonorSociety() {
        boolean isMasters = degree.equalsIgnoreCase("Masters");
        return isMasters && super.eligibleForHonorSociety();
    }

    @Override
    public String toString() {
        return super.toString() + " " + degree.toUpperCase();
    }
}