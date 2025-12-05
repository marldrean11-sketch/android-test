package com.example.filipinorecipeapp;

import java.util.ArrayList;

public class RecipeData {

    public static ArrayList<Recipe> getAllRecipes() {

        ArrayList<Recipe> recipes = new ArrayList<>();

        // ---------------- BREAKFAST ----------------
        recipes.add(new Recipe(
                "Tapsilog",
                "Filipino breakfast with tapa, egg and rice",
                "Beef tapa, egg, garlic rice",
                "1. Cook tapa\n2. Fry egg\n3. Serve with rice",
                R.drawable.tapsilog,
                "Breakfast"
        ));

        // ---------------- LUNCH ----------------
        recipes.add(new Recipe(
                "Chicken Adobo",
                "Classic Filipino lunch dish",
                "Chicken, Soy sauce, Vinegar, Garlic",
                "1. Cook chicken\n2. Simmer\n3. Serve",
                R.drawable.adobo,
                "Lunch"
        ));

        // ---------------- DINNER ----------------
        recipes.add(new Recipe(
                "Sinigang",
                "Sour Filipino soup perfect for dinner",
                "Pork, Tamarind, Vegetables",
                "1. Boil meat\n2. Add vegetables\n3. Add tamarind",
                R.drawable.sinigang,
                "Dinner"
        ));

        return recipes;
    }
}
