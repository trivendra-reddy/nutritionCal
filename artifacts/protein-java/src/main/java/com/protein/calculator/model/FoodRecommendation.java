package com.protein.calculator.model;

import java.util.List;

public class FoodRecommendation {
    private List<FoodItem> vegetarian;
    private List<FoodItem> nonVegetarian;
    private String tip;

    public FoodRecommendation(List<FoodItem> vegetarian, List<FoodItem> nonVegetarian, String tip) {
        this.vegetarian = vegetarian;
        this.nonVegetarian = nonVegetarian;
        this.tip = tip;
    }

    public List<FoodItem> getVegetarian() { return vegetarian; }
    public void setVegetarian(List<FoodItem> vegetarian) { this.vegetarian = vegetarian; }

    public List<FoodItem> getNonVegetarian() { return nonVegetarian; }
    public void setNonVegetarian(List<FoodItem> nonVegetarian) { this.nonVegetarian = nonVegetarian; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }
}
