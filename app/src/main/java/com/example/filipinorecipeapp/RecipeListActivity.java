package com.example.filipinorecipeapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecipeListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    RecipeAdapter adapter;
    ArrayList<Recipe> recipeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);

        recyclerView = findViewById(R.id.recyclerViewRecipes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recipeList = new ArrayList<>();

        // 1. Get the category sent from previous page
        String selectedCategory = getIntent().getStringExtra("CATEGORY");

        // 2. Get ALL recipes
        ArrayList<Recipe> allRecipes = RecipeData.getAllRecipes();

        // 3. Filter recipes by category
        for (Recipe recipe : allRecipes) {
            if (recipe.getCategory().equalsIgnoreCase(selectedCategory)) {
                recipeList.add(recipe);
            }
        }

        adapter = new RecipeAdapter(recipeList, recipe -> {
            Intent intent = new Intent(RecipeListActivity.this, RecipeDetailActivity.class);

            intent.putExtra("NAME", recipe.getName());
            intent.putExtra("DESC", recipe.getDescription());
            intent.putExtra("INGREDIENTS", recipe.getIngredients());
            intent.putExtra("STEPS", recipe.getSteps());
            intent.putExtra("IMAGE", recipe.getImageResId());

            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);
    }
}

