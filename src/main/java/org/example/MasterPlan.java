package org.example;

import java.util.HashMap;
import java.util.Map;

public class MasterPlan {
    private static final Map<Integer, CareerYear> years = new HashMap<>();

    // We initialize the years
    static {
        years.put(1, new Year1());
        years.put(2, new Year2());
        years.put(3, new Year3());
        years.put(4, new Year4());
    }

    public static void setupSpecialties(int choice) {
        Specialty selectedSpecialty = null;

        // Based on the 'choice' from Main, we create the object
        if (choice == 1) {
            selectedSpecialty = new ElectronicsSpecialty();
        } else if (choice == 2) {
            // selectedSpecialty = new IASpecialty(); // Assuming you created this file
        }

        // We inject the specialty into all years (Polymorphism)
        for (CareerYear year : years.values()) {
            // Since not all years might have setSpecialty (if not defined in interface)
            // we cast to Year1, Year2, etc., or better, we use the specific classes.
            if (year instanceof Year1) ((Year1) year).setSpecialty(selectedSpecialty);
            if (year instanceof Year2) ((Year2) year).setSpecialty(selectedSpecialty);
            if (year instanceof Year3) ((Year3) year).setSpecialty(selectedSpecialty);
            if (year instanceof Year4) ((Year4) year).setSpecialty(selectedSpecialty);
        }
    }

    public static String getActivity(int year, int month, int week, int day) {
        CareerYear selectedYear = years.get(year);
        return (selectedYear != null) ? selectedYear.getWeeklyActivity(month, week, day) : "❌ Year not found.";
    }
}