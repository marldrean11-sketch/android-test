package com.example.filipinorecipeapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Intent;
import android.widget.Button;




public class CategoryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_category, container, false);

        Button breakfast = view.findViewById(R.id.btnBreakfast);
        Button lunch = view.findViewById(R.id.btnLunch);
        Button dinner = view.findViewById(R.id.btnDinner);

        breakfast.setOnClickListener(v -> openDetail("Breakfast"));
        lunch.setOnClickListener(v -> openDetail("Lunch"));
        dinner.setOnClickListener(v -> openDetail("Dinner"));

        return view;
    }

    private void openDetail(String type) {
        Intent intent = new Intent(getActivity(), RecipeDetailActivity.class);
        intent.putExtra("CATEGORY_TYPE", type);
        startActivity(intent);
    }
}
