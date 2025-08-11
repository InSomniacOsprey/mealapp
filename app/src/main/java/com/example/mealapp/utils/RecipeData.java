package com.example.mealapp.utils;

import com.example.mealapp.models.Recipe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeData {
    public static List<Recipe> getRecipesByCategory(String category) {
        List<Recipe> recipes = new ArrayList<>();

        switch (category.toLowerCase()) {
            case "chicken":
                recipes.add(new Recipe("Grilled Chicken",
                        Arrays.asList("Chicken breast", "Olive oil", "Garlic", "Lemon"),
                        Arrays.asList("Marinate chicken", "Grill for 6 mins each side", "Serve hot")));
                recipes.add(new Recipe("Chicken Stir Fry",
                        Arrays.asList("Chicken thighs", "Soy sauce", "Veggies"),
                        Arrays.asList("Slice ingredients", "Stir-fry in pan", "Serve over rice")));
                recipes.add(new Recipe("BBQ Chicken",
                        Arrays.asList("Chicken legs", "BBQ sauce", "Salt", "Pepper"),
                        Arrays.asList("Season chicken", "Bake at 375°F for 45 mins", "Brush BBQ sauce and bake 10 more mins")));
                break;

            case "beef":
                recipes.add(new Recipe("Beef Tacos",
                        Arrays.asList("Ground beef", "Taco shells", "Cheese", "Lettuce"),
                        Arrays.asList("Cook beef", "Assemble tacos", "Top with veggies")));
                recipes.add(new Recipe("Beef Stew",
                        Arrays.asList("Beef cubes", "Carrots", "Potatoes", "Broth"),
                        Arrays.asList("Brown beef", "Add veggies", "Simmer for 2 hours")));
                recipes.add(new Recipe("Steak",
                        Arrays.asList("Steak", "Salt", "Pepper", "Butter"),
                        Arrays.asList("Season steak", "Sear in pan", "Rest and serve")));
                break;

            case "pork":
                recipes.add(new Recipe("Pork Chops",
                        Arrays.asList("Pork chops", "Salt", "Paprika", "Garlic powder"),
                        Arrays.asList("Season pork", "Pan fry for 4 mins each side", "Let rest")));
                recipes.add(new Recipe("Pulled Pork",
                        Arrays.asList("Pork shoulder", "BBQ sauce", "Onion", "Spices"),
                        Arrays.asList("Slow cook for 8 hours", "Shred meat", "Mix with sauce")));
                recipes.add(new Recipe("Pork Fried Rice",
                        Arrays.asList("Cooked rice", "Pork", "Egg", "Peas", "Soy sauce"),
                        Arrays.asList("Cook pork", "Add rice and veggies", "Stir-fry all together")));
                break;

            default:
                break;
        }

        return recipes;
    }
}
