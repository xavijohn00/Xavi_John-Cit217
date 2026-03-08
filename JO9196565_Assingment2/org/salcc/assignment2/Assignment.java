package org.salcc.assignment2;

public class Assignment extends GradedItem {

    private String specification;
    private String dataSource;

    public Assignment(String name, int month, int day, int hour, int min, double grade,
    String specification, String dataSource) {

        super(name, month, day, hour, min, grade);
        this.specification = specification;
        this.dataSource = dataSource;
    }

    @Override
    public String toString() {
        return super.toString() + " : specification = " + specification + " : datasource = " + dataSource;
    }
}