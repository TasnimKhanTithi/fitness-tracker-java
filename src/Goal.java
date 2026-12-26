import java.io.*;
import java.util.*;
import java.time.LocalDate;

class Goal implements Serializable {
    private String category; // Added category field
    private String description;
    private double targetValue;
    private double currentValue;
    private LocalDate deadline;

    public Goal(String category, String description, double targetValue, LocalDate deadline) {
        this.category = category;
        this.description = description;
        this.targetValue = targetValue;
        this.currentValue = 0;
        this.deadline = deadline;
    }

    public String getCategory() { return category; }
    public String getDescription() {
        return description;
    }


    public void updateProgress(double progress) {
        currentValue += progress;
        if (currentValue > targetValue) {
            currentValue = targetValue;
        }
    }

    public boolean isGoalCompleted() {
        return currentValue >= targetValue;
    }

    public void displayProgress() {
        double percentage = (currentValue / targetValue) * 100;
        System.out.println("[" + category + "] Goal: " + description + " | Deadline: " +
                (deadline != null ? deadline : "None"));
        System.out.println("Progress: " + (int) percentage + "%");
        System.out.print("[");
        int completed = (int) (percentage / 10);
        for (int i = 0; i < 10; i++) {
            System.out.print(i < completed ? "=" : " ");
        }
        System.out.println("]");
        if (isGoalCompleted()) {
            System.out.println("🎉 Goal achieved!");
        }
    }
}
