# Foods of Tomorrow - Meal App

An Android app built in Java and XML that lets users explore recipes by category (Chicken, Beef, Pork, Favorites) and view step-by-step instructions with ingredients.  
The app supports favoriting recipes for quick access later.

## Features
- 🐔 **Browse Recipes by Category** – Chicken, Beef, Pork, and more.
- ⭐ **Favorite Recipes** – Save recipes for easy access.
- 📜 **Detailed Recipe Pages** – View ingredients and cooking steps.
- 🎨 **Custom Background** – Themed screens with images like `food.jpg` and `cooking.jpg`.

Vocabulary
Recipe: A meal entry with a title, category, nutrition, ingredients, and steps.
Category: The protein type for a recipe (e.g., Chicken, Beef, Pork).
Ingredients: A semicolon-separated list of items required for the recipe.
Favorites: Your starred recipes for quick access.

How to use:
- When you first open the app user will be prompted with Choices of Meat or Favorites.
- After making a choice the user will be shown a variety of recipes to chice from.
- After chooseing the user will be shown The recipe but also a chice to favorite.
- If the user choices to favorite the user will then be able to see the meal from the favorites section.

## Tech Stack
- **Language**: Java
- **UI**: XML Layouts
- **Architecture**: MVC (Model-View-Controller)
- **Libraries**:
  - AndroidX AppCompat
  - RecyclerView
