package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🏗️ JAVA SENIOR ROADMAP SYSTEM v9.0");
        System.out.println("==================================");

        // 1. CONFIGURATION STEP (The choice)
        System.out.println("CHOOSE YOUR SPECIALTY FOCUS:");
        System.out.println("1. Electronics Mode (Hardware-level logic)");
        System.out.println("2. AI Mode (Data & Algorithms focus)");
        System.out.println("3. Pure Software Engineering");
        System.out.print("Enter choice (1-3): ");
        int choice = scanner.nextInt();

        // We tell MasterPlan to prepare the years with this choice
        MasterPlan.setupSpecialties(choice);

        System.out.println("\n✅ System Configured. Now, let's check your plan.");
        System.out.println("--------------------------------------------------");

        // 2. QUERY STEP (The 4 questions)
        System.out.print("Select Year (1-4): "); int yr = scanner.nextInt();
        System.out.print("Select Month (1-12): "); int mo = scanner.nextInt();
        System.out.print("Select Week (1-4): "); int wk = scanner.nextInt();
        System.out.print("Select Day (1-6): "); int dy = scanner.nextInt();

        String report = MasterPlan.getActivity(yr, mo, wk, dy);

        System.out.println("\n--- YOUR TECHNICAL REPORT ---");
        System.out.println(report);
        System.out.println("-----------------------------");

        scanner.close();
    }
}