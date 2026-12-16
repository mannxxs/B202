package com.algorithmssolutions.sms;

/** Centralised grading policy. Thresholds are illustrative and can be changed. */
public final class GradeCalculator {
    private GradeCalculator() {}

    public static String gradeFor(double average) {
        if (average < 0 || average > 100 || Double.isNaN(average)) {
            throw new IllegalArgumentException("Average must be between 0 and 100.");
        }
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        if (average >= 50) return "E";
        return "F";
    }
}
