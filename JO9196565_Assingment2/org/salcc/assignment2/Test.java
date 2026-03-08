package org.salcc.assignment2;

public class Test {

    public static void main(String[] args) {

        Exam exam = new Exam(
            "Final",12,13,8,0,0.78,"final.pdf"
        );

        Assignment lab = new Assignment(
            "Lab 1",8,26,23,59,0.50,"lab1.pdf","calendar.csv"
        );

        GradedItemList list = new GradedItemList();

        list.addItem(exam);
        list.addItem(lab);

        System.out.println(list);
    }
}