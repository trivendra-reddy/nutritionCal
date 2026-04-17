package com.protein.calculator.service;

import com.protein.calculator.model.FoodItem;
import com.protein.calculator.model.FoodRecommendation;
import com.protein.calculator.model.ProteinRequest;
import com.protein.calculator.model.ProteinResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProteinCalculatorService {

    public ProteinResult calculate(ProteinRequest request) {
        double weightKg = convertToKg(request.getWeight(), request.getWeightUnit());
        String ageGroup = determineAgeGroup(request.getAge());
        double[] activityMultiplier = getActivityMultiplier(request.getActivityLevel());
        double[] goalMultiplier = getGoalMultiplier(request.getGoal());

        double baseMin = weightKg * activityMultiplier[0] * goalMultiplier[0];
        double baseMax = weightKg * activityMultiplier[1] * goalMultiplier[1];

        baseMin = applyAgeAdjustment(baseMin, request.getAge());
        baseMax = applyAgeAdjustment(baseMax, request.getAge());

        double recommended = (baseMin + baseMax) / 2.0;

        ProteinResult result = new ProteinResult();
        result.setMinProtein(Math.round(baseMin * 10.0) / 10.0);
        result.setMaxProtein(Math.round(baseMax * 10.0) / 10.0);
        result.setRecommendedProtein(Math.round(recommended * 10.0) / 10.0);
        result.setWeightKg(Math.round(weightKg * 10.0) / 10.0);
        result.setWeightUnit(request.getWeightUnit());
        result.setAgeGroup(ageGroup);
        result.setActivityLevel(request.getActivityLevel());
        result.setGoal(request.getGoal());
        result.setExplanation(buildExplanation(request, ageGroup));
        result.setFoodRecommendation(getFoodRecommendation(request.getGoal()));

        return result;
    }

    private double convertToKg(double weight, String unit) {
        if ("lbs".equalsIgnoreCase(unit)) {
            return weight * 0.453592;
        }
        return weight;
    }

    private String determineAgeGroup(int age) {
        if (age < 18) return "Youth (under 18)";
        if (age < 30) return "Young Adult (18-29)";
        if (age < 50) return "Adult (30-49)";
        if (age < 65) return "Middle-aged Adult (50-64)";
        return "Older Adult (65+)";
    }

    private double[] getActivityMultiplier(String level) {
        return switch (level.toLowerCase()) {
            case "sedentary" -> new double[]{0.8, 1.0};
            case "light" -> new double[]{1.0, 1.2};
            case "moderate" -> new double[]{1.2, 1.4};
            case "active" -> new double[]{1.4, 1.7};
            case "very_active" -> new double[]{1.6, 2.0};
            default -> new double[]{0.8, 1.0};
        };
    }

    private double[] getGoalMultiplier(String goal) {
        return switch (goal.toLowerCase()) {
            case "lose_weight" -> new double[]{1.0, 1.2};
            case "maintain" -> new double[]{0.9, 1.1};
            case "gain_muscle" -> new double[]{1.2, 1.5};
            case "athletic_performance" -> new double[]{1.3, 1.7};
            default -> new double[]{0.9, 1.1};
        };
    }

    private double applyAgeAdjustment(double protein, int age) {
        if (age < 18) {
            return protein * 1.05;
        } else if (age >= 65) {
            return protein * 1.15;
        }
        return protein;
    }

    private String buildExplanation(ProteinRequest request, String ageGroup) {
        StringBuilder sb = new StringBuilder();
        sb.append("Based on your age group (").append(ageGroup).append("), ");

        if (request.getAge() < 18) {
            sb.append("growing bodies need extra protein to support development. ");
        } else if (request.getAge() >= 65) {
            sb.append("older adults require more protein to prevent muscle loss (sarcopenia). ");
        } else {
            sb.append("adults have standard protein requirements. ");
        }

        sb.append("Your ").append(request.getActivityLevel().replace("_", " ")).append(" activity level ");
        sb.append("and goal to ").append(request.getGoal().replace("_", " ")).append(" ");
        sb.append("further shape your daily protein needs.");

        return sb.toString();
    }

    private FoodRecommendation getFoodRecommendation(String goal) {
        return switch (goal.toLowerCase()) {
            case "lose_weight" -> new FoodRecommendation(
                List.of(
                    new FoodItem("Greek Yogurt (Non-fat)", "10g / 100g", "1 cup (200g)", "High protein, low calorie, promotes satiety"),
                    new FoodItem("Lentils (Dal)", "9g / 100g", "1 cup cooked", "High fiber keeps you full longer"),
                    new FoodItem("Paneer (Low-fat)", "18g / 100g", "100g serving", "Casein protein for slow digestion"),
                    new FoodItem("Edamame", "11g / 100g", "1 cup", "Complete protein with fiber"),
                    new FoodItem("Tofu (Firm)", "8g / 100g", "150g serving", "Low calorie, versatile protein source"),
                    new FoodItem("Chickpeas", "19g / 100g", "1 cup cooked", "Protein + fiber combo reduces hunger")
                ),
                List.of(
                    new FoodItem("Chicken Breast (Skinless)", "31g / 100g", "150g serving", "Leanest protein, very low fat"),
                    new FoodItem("Tuna (Canned, in water)", "30g / 100g", "1 can (150g)", "Extremely lean, rich in omega-3"),
                    new FoodItem("Egg Whites", "11g / 100g", "3 egg whites", "Zero fat, pure protein"),
                    new FoodItem("Turkey Breast", "29g / 100g", "150g serving", "Low fat, high protein, filling"),
                    new FoodItem("Cod / White Fish", "20g / 100g", "200g fillet", "Low calorie dense protein"),
                    new FoodItem("Shrimp", "24g / 100g", "150g serving", "Very low calorie, high protein")
                ),
                "Focus on lean, high-volume foods that keep you full. Pair protein with vegetables to maximize satiety while staying in a calorie deficit."
            );

            case "maintain" -> new FoodRecommendation(
                List.of(
                    new FoodItem("Paneer", "18g / 100g", "100g serving", "Balanced protein with healthy fats"),
                    new FoodItem("Quinoa", "14g / 100g", "1 cup cooked", "Complete protein with all amino acids"),
                    new FoodItem("Black Beans", "21g / 100g", "1 cup cooked", "Protein + complex carbs for energy"),
                    new FoodItem("Milk (Full-fat)", "3.4g / 100ml", "2 glasses (500ml)", "Protein with calcium for bone health"),
                    new FoodItem("Almonds", "21g / 100g", "30g handful", "Protein with heart-healthy fats"),
                    new FoodItem("Moong Dal", "24g / 100g", "1 cup cooked", "Easy to digest, high protein legume")
                ),
                List.of(
                    new FoodItem("Whole Eggs", "13g / 100g", "2 large eggs", "Perfect amino acid profile"),
                    new FoodItem("Salmon", "25g / 100g", "150g fillet", "Protein + omega-3 for overall health"),
                    new FoodItem("Chicken Thigh", "26g / 100g", "150g serving", "More flavorful, balanced macros"),
                    new FoodItem("Greek Yogurt", "10g / 100g", "1 cup (200g)", "Probiotics + protein for gut health"),
                    new FoodItem("Lean Beef (Sirloin)", "27g / 100g", "120g serving", "Rich in iron, zinc, and B12"),
                    new FoodItem("Sardines", "25g / 100g", "1 can (100g)", "Omega-3 rich, bone-strengthening")
                ),
                "Aim for balanced meals combining protein, complex carbs, and healthy fats. Consistency matters more than perfection — eat a variety of sources."
            );

            case "gain_muscle" -> new FoodRecommendation(
                List.of(
                    new FoodItem("Paneer", "18g / 100g", "200g serving", "Casein protein supports overnight muscle repair"),
                    new FoodItem("Soybean / Soya Chunks", "52g / 100g", "100g serving", "Highest plant protein — muscle builder"),
                    new FoodItem("Kidney Beans (Rajma)", "24g / 100g", "1.5 cups cooked", "Protein + carbs for muscle glycogen"),
                    new FoodItem("Hemp Seeds", "31g / 100g", "3 tbsp", "Complete amino acids for muscle synthesis"),
                    new FoodItem("Tempeh", "19g / 100g", "150g serving", "Fermented soy, rich in BCAAs"),
                    new FoodItem("Pumpkin Seeds", "30g / 100g", "50g serving", "Zinc + protein for testosterone and muscle growth")
                ),
                List.of(
                    new FoodItem("Chicken Breast", "31g / 100g", "200g serving", "Gold standard for lean muscle building"),
                    new FoodItem("Whole Eggs", "13g / 100g", "3-4 eggs", "Leucine-rich for protein synthesis"),
                    new FoodItem("Cottage Cheese", "11g / 100g", "200g serving", "Slow-digesting casein for overnight recovery"),
                    new FoodItem("Beef (Lean Mince)", "26g / 100g", "200g serving", "Creatine + protein for strength gains"),
                    new FoodItem("Whey Protein (Shake)", "80g / 100g", "1 scoop (30g)", "Fast-absorbing post-workout protein"),
                    new FoodItem("Tuna Steak", "30g / 100g", "200g serving", "High protein, supports muscle anabolism")
                ),
                "Consume protein within 30-45 minutes after training for best muscle synthesis. Spread intake evenly across 4-5 meals. Pair with complex carbs to fuel workouts."
            );

            case "athletic_performance" -> new FoodRecommendation(
                List.of(
                    new FoodItem("Soya Chunks", "52g / 100g", "100g serving", "Highest plant protein for athletic recovery"),
                    new FoodItem("Quinoa", "14g / 100g", "1.5 cups cooked", "Complete protein + carbs for endurance"),
                    new FoodItem("Greek Yogurt", "10g / 100g", "200g serving", "Fast recovery with probiotics"),
                    new FoodItem("Chia Seeds", "17g / 100g", "3 tbsp", "Omega-3 reduces exercise inflammation"),
                    new FoodItem("Lentils", "9g / 100g", "1.5 cups cooked", "Sustained energy + protein"),
                    new FoodItem("Peanut Butter", "25g / 100g", "3 tbsp", "Quick energy + protein pre-workout")
                ),
                List.of(
                    new FoodItem("Chicken Breast", "31g / 100g", "200g serving", "Lean protein for speed and endurance"),
                    new FoodItem("Salmon", "25g / 100g", "200g fillet", "Omega-3 fights inflammation, boosts recovery"),
                    new FoodItem("Whole Eggs", "13g / 100g", "3 eggs", "Complete amino acid profile for performance"),
                    new FoodItem("Turkey Breast", "29g / 100g", "200g serving", "High protein, low fat — athlete favorite"),
                    new FoodItem("Beef Liver", "29g / 100g", "150g serving", "Iron + B12 for oxygen transport and stamina"),
                    new FoodItem("Milk (Chocolate)", "3.4g / 100ml", "500ml", "Post-workout carb+protein recovery drink")
                ),
                "Time your protein intake around training sessions — before for fuel, after for recovery. Stay hydrated and include anti-inflammatory foods like salmon and chia seeds."
            );

            default -> new FoodRecommendation(
                List.of(
                    new FoodItem("Paneer", "18g / 100g", "100g serving", "Versatile protein source"),
                    new FoodItem("Lentils", "9g / 100g", "1 cup cooked", "Plant-based protein staple"),
                    new FoodItem("Greek Yogurt", "10g / 100g", "200g serving", "Easy daily protein")
                ),
                List.of(
                    new FoodItem("Chicken Breast", "31g / 100g", "150g serving", "Lean protein staple"),
                    new FoodItem("Eggs", "13g / 100g", "2 eggs", "Versatile complete protein"),
                    new FoodItem("Fish", "22g / 100g", "150g fillet", "Healthy protein option")
                ),
                "Eat a variety of protein sources throughout the day."
            );
        };
    }
}
