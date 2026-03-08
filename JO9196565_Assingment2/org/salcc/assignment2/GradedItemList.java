package org.salcc.assignment2;

import java.util.ArrayList;

public class GradedItemList {

    private ArrayList<GradedItem> items;

    public GradedItemList() {
        items = new ArrayList<>();
    }

    public void addItem(GradedItem item) {
        items.add(item);
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        for (GradedItem g : items) {
        result.append(g.toString()).append("\n");
        }

    return result.toString();
    }
}