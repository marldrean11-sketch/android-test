package com.example.filipinorecipeapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {

    TextView recipeName, recipeDesc, recipeIngredients, recipeSteps;
    ImageView recipeImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        // Correct IDs based on your XML
        recipeName = findViewById(R.id.detailDescription); // title
        recipeDesc = findViewById(R.id.detailDesc);         // description
        recipeIngredients = findViewById(R.id.detailIngredients);
        recipeSteps = findViewById(R.id.detailSteps);
        recipeImage = findViewById(R.id.detailImage);

        // Get data from Intent
        String name = getIntent().getStringExtra("NAME");
        String desc = getIntent().getStringExtra("DESC");
        String ingredients = getIntent().getStringExtra("INGREDIENTS");
        String steps = getIntent().getStringExtra("STEPS");
        int image = getIntent().getIntExtra("IMAGE", 0);

        // Set data to views
        recipeName.setText(name);
        recipeDesc.setText(desc);
        recipeIngredients.setText(ingredients);
        recipeSteps.setText(steps);
        recipeImage.setImageResource(image);

        if (image != 0) {
            recipeImage.setImageResource(image);
        }
    }
}
