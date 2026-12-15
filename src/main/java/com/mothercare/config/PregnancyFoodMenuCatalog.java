
package com.mothercare.config;

import java.util.List;

public final class PregnancyFoodMenuCatalog {

    private PregnancyFoodMenuCatalog() {
    }

    // BREAKFAST / TIFFIN

    private static final List<String> BREAKFAST = List.of(
        "Idli with sambar",
        "Vegetable upma",
        "Pesarattu with chutney",
        "Vegetable poha",
        "Ragi dosa with sambar",
        "Oats porridge with pasteurised milk",
        "Whole wheat bread with peanut butter",
        "Vegetable uthappam",
        "Moong dal cheela",
        "Chapati with vegetable curry",
        "Ragi porridge",
        "Vegetable semiya upma",
        "Steamed dhokla",
        "Vegetable sandwich",
        "Vegetable pongal with sambar",
        "Millet porridge",
        "Bread with fully cooked egg",
        "Multigrain dosa",
        "Vegetable paratha with curd",
        "Wheat dosa with vegetable curry",
        "Oats with banana"
    );

    // FRUITS

    private static final List<String> FRUITS = List.of(
        "Apple",
        "Banana",
        "Orange",
        "Pomegranate",
        "Guava",
        "Pear",
        "Sweet lime",
        "Watermelon",
        "Ripe mango",
        "Avocado",
        "Kiwi",
        "Washed grapes",
        "Apple and banana salad",
        "Orange and pomegranate salad",
        "Seasonal fruit salad",
        "Muskmelon",
        "Washed strawberries",
        "Custard apple",
        "Washed blueberries",
        "Guava and orange slices",
        "Apple and pear slices"
    );

    // LUNCH

    private static final List<String> LUNCH = List.of(
        "Rice with dal and cooked vegetables",
        "Chapati with paneer curry",
        "Rice with spinach dal",
        "Vegetable khichdi with curd",
        "Rice with sambar and cucumber salad",
        "Chapati with chickpea curry",
        "Rajma rice with vegetables",
        "Rice with tomato dal and beans curry",
        "Vegetable pulao with curd",
        "Chapati with mixed vegetables and dal",
        "Brown rice with cooked lentils",
        "Rice with pumpkin dal",
        "Millet rice with vegetable sambar",
        "Rice with carrot curry and dal",
        "Chapati with spinach and paneer",
        "Rice with fully cooked egg curry",
        "Rice with beetroot curry and dal",
        "Chapati with green peas curry",
        "Curd rice with cooked vegetables and dal",
        "Vegetable rice with cooked chickpeas",
        "Rice with bottle gourd curry and dal"
    );

    // EVENING SNACKS

    private static final List<String> EVENING_SNACK = List.of(
        "Roasted chana",
        "Steamed sweet corn salad",
        "Pasteurised buttermilk",
        "Roasted makhana",
        "Plain yogurt with fruit",
        "Unsalted almonds and walnuts",
        "Cooked chickpea salad",
        "Pasteurised unsweetened orange juice",
        "Steamed sweet potato",
        "Whole wheat vegetable sandwich",
        "Fresh cucumber and carrot salad",
        "Boiled moong bean salad",
        "Pasteurised unsweetened apple juice",
        "Vegetable soup",
        "Roasted peanuts",
        "Banana with pasteurised yogurt",
        "Steamed vegetable cutlet",
        "Cooked lentil salad",
        "Pasteurised milk with dates",
        "Steamed dhokla",
        "Fresh seasonal fruit bowl"
    );

    // DINNER

    private static final List<String> DINNER = List.of(
        "Chapati with vegetable curry and dal",
        "Vegetable khichdi with curd",
        "Rice with beans and dal",
        "Ragi roti with vegetable curry and dal",
        "Vegetable soup with chapati and paneer",
        "Rice with pumpkin dal",
        "Chapati with chickpea curry",
        "Vegetable dosa with sambar",
        "Rice with spinach dal",
        "Chapati with carrot curry and dal",
        "Millet khichdi with vegetables",
        "Rice with vegetable sambar",
        "Chapati with paneer curry",
        "Vegetable pongal with sambar",
        "Rice with tomato dal",
        "Chapati with green peas curry",
        "Vegetable oats with cooked lentils",
        "Rice with beetroot curry and dal",
        "Chapati with fully cooked egg curry",
        "Vegetable pulao with curd",
        "Chapati with bottle gourd curry and dal"
    );

    public static List<String> getOptions(
            int weekNumber,
            int dayIndex,
            String mealType) {

        List<String> foods = switch (mealType) {

            case "BREAKFAST" -> BREAKFAST;

            case "FRUITS" -> FRUITS;

            case "LUNCH" -> LUNCH;

            case "EVENING_SNACK" -> EVENING_SNACK;

            case "DINNER" -> DINNER;

            default -> throw new IllegalArgumentException(
                    "Invalid meal type");
        };

        int index = Math.floorMod(
                (weekNumber - 1) * 5 + dayIndex * 3,
                foods.size());

        return List.of(
            foods.get(index),
            foods.get((index + 1) % foods.size()),
            foods.get((index + 2) % foods.size())
        );
    }
}
