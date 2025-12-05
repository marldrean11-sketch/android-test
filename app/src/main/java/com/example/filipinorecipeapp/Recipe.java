package com.example.filipinorecipeapp;

public class Recipe {

    private String name;
    private String description;
    private String ingredients;
    private String steps;
    private int imageResId;
    private String category;

    public Recipe(String name, String description, String ingredients, String steps, int imageResId, String category) {
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.steps = steps;
        this.imageResId = imageResId;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getSteps() {
        return steps;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCategory() {
        return category;
    }
}
