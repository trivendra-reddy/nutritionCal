package com.protein.calculator.model;

public class FoodItem {
    private String name;
    private String proteinPer100g;
    private String serving;
    private String benefit;

    public FoodItem(String name, String proteinPer100g, String serving, String benefit) {
        this.name = name;
        this.proteinPer100g = proteinPer100g;
        this.serving = serving;
        this.benefit = benefit;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getProteinPer100g() { return proteinPer100g; }
    public void setProteinPer100g(String proteinPer100g) { this.proteinPer100g = proteinPer100g; }

    public String getServing() { return serving; }
    public void setServing(String serving) { this.serving = serving; }

    public String getBenefit() { return benefit; }
    public void setBenefit(String benefit) { this.benefit = benefit; }
}
