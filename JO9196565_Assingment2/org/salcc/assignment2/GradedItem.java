package org.salcc.assignment2;

public class GradedItem {

    private String name;
    private int month;
    private int day;
    private int hour;
    private int min;
    private double grade;

    public GradedItem(String name, int month, int day, int hour, int min, double grade) {
        this.name = name;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.min = min;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " (date: " + month + "-" + day + " at " + hour + ":" + min + ") : grade = " + grade;
    }
}