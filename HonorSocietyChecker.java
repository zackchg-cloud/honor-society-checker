/**
 * Author: Zachary Gunn
 * Project: Honor Society Checker
 * Date: 2026
 * Description: Reads student data from a file, computes GPA threshold,
 *              and prints eligible honor society members.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class HonorSocietyChecker {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        double totalGpa = 0.0;

        File file = new File("students.txt");
        Scanner input;

        try {
            input = new Scanner(file);
        } catch (FileNotFoundException e) {
            System.out.println("Error: students.txt file not found.");
            return;
        }

        while (input.hasNext()) {
            String name = input.next();
            int hours = input.nextInt();
            int points = input.nextInt();
            String lastField = input.next();

            Student s;

            if (lastField.equalsIgnoreCase("Freshman") ||
                    lastField.equalsIgnoreCase("Sophomore") ||
                    lastField.equalsIgnoreCase("Junior") ||
                    lastField.equalsIgnoreCase("Senior")) {

                s = new Undergraduate(name, hours, points, lastField);

            } else {
                s = new Graduate(name, hours, points, lastField);
            }

            students.add(s);
            totalGpa += s.gpa();
        }

        input.close();

        double avgGpa = totalGpa / students.size();
        double threshold = (avgGpa + 4.0) / 2.0;

        Student.setGpaThreshold(threshold);

        System.out.printf("GPA threshold for membership is %.2f%n", threshold);

        for (Student s : students) {
            if (s.eligibleForHonorSociety()) {
                System.out.println(s.toString());
            }
        }
    }
}