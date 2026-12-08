package org.example.expenses_tracker.models;

import java.util.List;

import lombok.Data;

@Data
public class Expenses {
    private int id;
    private double price;
    private String category;
    private String description;

    public Expenses(int id, double price, String category, String desc) {
        this.id = id;
        this.price = price;
        this.category = category;
        this.description = desc;
    }

    public static List<Expenses> generateList() {
        return List.of(new Expenses(1, 29.70, "Food", "Bought groceries"),
                new Expenses(2, 99.98, "Health", "Doctor"),
                new Expenses(3, 47.06, "Clothes", "Bought a pair of new jeans"));
    }
}
