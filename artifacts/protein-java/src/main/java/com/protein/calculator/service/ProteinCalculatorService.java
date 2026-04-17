package com.protein.calculator.service;

import com.protein.calculator.model.ProteinRequest;
import com.protein.calculator.model.ProteinResult;
import org.springframework.stereotype.Service;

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
}
