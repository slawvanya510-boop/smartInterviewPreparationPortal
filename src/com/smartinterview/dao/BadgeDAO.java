package com.smartinterview.dao;

public class BadgeDAO {

    public String getBadge(String category, double percentage) {

        if (percentage >= 80) {

            if (category.equalsIgnoreCase("Java")) {
                return "Java Master";
            }

            if (category.equalsIgnoreCase("SQL")) {
                return "SQL Expert";
            }
        }

        if (category.equalsIgnoreCase("Aptitude") && percentage >= 90) {
            return "Aptitude Champion";
        }

        return "First Quiz";
    }
}