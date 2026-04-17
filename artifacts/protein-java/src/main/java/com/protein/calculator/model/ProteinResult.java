package com.protein.calculator.model;

public class ProteinResult {

    private double minProtein;
    private double maxProtein;
    private double recommendedProtein;
    private String weightUnit;
    private double weightKg;
    private String ageGroup;
    private String activityLevel;
    private String goal;
    private String explanation;
    private FoodRecommendation foodRecommendation;

    public double getMinProtein() { return minProtein; }
    public void setMinProtein(double minProtein) { this.minProtein = minProtein; }

    public double getMaxProtein() { return maxProtein; }
    public void setMaxProtein(double maxProtein) { this.maxProtein = maxProtein; }

    public double getRecommendedProtein() { return recommendedProtein; }
    public void setRecommendedProtein(double recommendedProtein) { this.recommendedProtein = recommendedProtein; }

    public String getWeightUnit() { return weightUnit; }
    public void setWeightUnit(String weightUnit) { this.weightUnit = weightUnit; }

    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }

    public String getAgeGroup() { return ageGroup; }
    public void setAgeGroup(String ageGroup) { this.ageGroup = ageGroup; }

    public String getActivityLevel() { return activityLevel; }
    public void setActivityLevel(String activityLevel) { this.activityLevel = activityLevel; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public FoodRecommendation getFoodRecommendation() { return foodRecommendation; }
    public void setFoodRecommendation(FoodRecommendation foodRecommendation) { this.foodRecommendation = foodRecommendation; }
}
