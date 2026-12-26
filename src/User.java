import java.io.*;
import java.util.*;
import java.time.LocalDate;

class User extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int idCounter = 1001;
    private int userId;
    private List<Goal> fitnessGoals;
    private List<String> workoutRoutine;
    private List<String> nutritionLog;
    private double totalCaloriesBurned;
    private double dailyWaterIntake;
    private double sleepHours;
    private double totalWorkoutTime;
    private List<String> moodLog;
    private Map<String, List<String>> activityLog;

    private static final double WATER_GOAL = 2.0;

    public User(String name, int age, double weight, double height) {
        super(name, age, weight, height);
        this.userId = idCounter++;
        this.fitnessGoals = new ArrayList<>();
        this.workoutRoutine = new ArrayList<>();
        this.nutritionLog = new ArrayList<>();
        this.moodLog = new ArrayList<>();
        this.activityLog = new HashMap<>();
        this.totalCaloriesBurned = 0;
        this.dailyWaterIntake = 0;
        this.sleepHours = 0;
        this.totalWorkoutTime = 0;
    }

    public int getUserId() { return userId; }

    public void addGoal(String category, String description, double targetValue, LocalDate deadline) {
        fitnessGoals.add(new Goal(category, description, targetValue, deadline));
        System.out.println("Goal added successfully under category: " + category);
    }

    public void logCaloriesBurned(double calories) {
        totalCaloriesBurned += calories;
        for (Goal goal : fitnessGoals) {
            if (goal.getCategory().equalsIgnoreCase("Calories")) {
                goal.updateProgress(calories);
            }
        }
    }

    public void addWorkout(String workout) {
        workoutRoutine.add(workout);
    }

    public void viewWorkoutRoutine() {
        System.out.println("\n--- Workout Routine ---");
        if (workoutRoutine.isEmpty()) {
            System.out.println("No workouts added yet!");
        } else {
            for (String workout : workoutRoutine) {
                System.out.println("- " + workout);
            }
        }
    }

    public void addNutrition(String foodItem) {
        nutritionLog.add(foodItem);
    }

    public void viewNutritionLog() {
        System.out.println("\n--- Nutrition Log ---");
        if (nutritionLog.isEmpty()) {
            System.out.println("No food items logged yet!");
        } else {
            for (String item : nutritionLog) {
                System.out.println("- " + item);
            }
        }
    }

    public void viewGoals() {
        System.out.println("\n--- Fitness Goals ---");
        if (fitnessGoals.isEmpty()) {
            System.out.println("No goals set yet!");
        } else {
            Map<String, List<Goal>> categorizedGoals = new HashMap<>();
            for (Goal goal : fitnessGoals) {
                categorizedGoals.putIfAbsent(goal.getCategory(), new ArrayList<>());
                categorizedGoals.get(goal.getCategory()).add(goal);
            }

            categorizedGoals.forEach((category, goals) -> {
                System.out.println("Category: " + category);
                goals.forEach(Goal::displayProgress);
            });
        }
    }

    public void logWorkoutTime(double minutes) {
        totalWorkoutTime += minutes;
        for (Goal goal : fitnessGoals) {
            if (goal.getCategory().equalsIgnoreCase("Workout Time")) {
                goal.updateProgress(minutes);
            }
        }
        System.out.printf("Logged %.2f minutes of workout. Total: %.2f minutes.\n", minutes, totalWorkoutTime);
    }

    public void viewWorkoutTime() {
        System.out.printf("\nTotal Workout Time: %.2f minutes\n", totalWorkoutTime);
        if (totalWorkoutTime < 150) {
            System.out.println("Recommendation: Aim for at least 150 minutes of moderate exercise per week.");
        } else {
            System.out.println("Great! You're meeting or exceeding workout recommendations.");
        }
    }

    public double calculateBMI() {
        double heightInMeters = getHeight() / 100;
        return getWeight() / (heightInMeters * heightInMeters);

    }

    public void logWaterIntake(double liters) {
        dailyWaterIntake += liters;
        if (dailyWaterIntake > WATER_GOAL) {
            dailyWaterIntake = WATER_GOAL;
        }
        System.out.printf("Logged %.2f liters of water. Total: %.2f/%.2f liters.\n", liters, dailyWaterIntake, WATER_GOAL);
    }

    public void viewWaterIntake() {
        double percentage = (dailyWaterIntake / WATER_GOAL) * 100;
        System.out.printf("\nWater Intake: %.2f/%.2f liters (%.0f%%)\n", dailyWaterIntake, WATER_GOAL, percentage);
        System.out.print("[");
        int completed = (int) (percentage / 10);
        for (int i = 0; i < 10; i++) {
            System.out.print(i < completed ? "=" : " ");
        }
        System.out.println("]");
    }

    public void logSleepHours(double hours) {
        sleepHours += hours;
        for (Goal goal : fitnessGoals) {
            if (goal.getCategory().equalsIgnoreCase("Sleep Hours")) {
                goal.updateProgress(hours);
            }
        }
        System.out.printf("Logged %.2f hours of sleep. Total: %.2f hours.\n", hours, sleepHours);
    }

    public void viewSleepHours() {
        System.out.printf("\nTotal Sleep Hours: %.2f\n", sleepHours);
        if (sleepHours < 7) {
            System.out.println("Recommendation: Try to get at least 7-8 hours of sleep per night.");
        } else {
            System.out.println("Great! You're getting enough rest.");
        }
    }

    public void logMood(String mood) {
        moodLog.add(mood);
        System.out.println("Mood logged: " + mood);
    }

    public void viewMoodLog() {
        System.out.println("\n--- Mood Log ---");
        if (moodLog.isEmpty()) {
            System.out.println("No moods logged yet.");
        } else {
            for (String mood : moodLog) {
                System.out.println("- " + mood);
            }
        }
    }

    public void logActivity(String category, String activity) {
        activityLog.putIfAbsent(category, new ArrayList<>());
        activityLog.get(category).add(activity);
        System.out.printf("Logged activity: %s under %s.\n", activity, category);
    }

    public void viewActivityLog() {
        System.out.println("\n--- Activity Log ---");
        if (activityLog.isEmpty()) {
            System.out.println("No activities logged yet.");
        } else {
            activityLog.forEach((category, activities) -> {
                System.out.println(category + ":");
                for (String activity : activities) {
                    System.out.println("  - " + activity);
                }
            });
        }
    }

    @Override
    public void provideRecommendations() {
        System.out.println("\n--- Recommendations ---");
        for (Goal goal : fitnessGoals) {
            if (!goal.isGoalCompleted()) {
                switch (goal.getCategory()) {
                    case "Calories" -> System.out.println("Focus on burning more calories. Try cardio or HIIT workouts.");
                    case "Sleep Hours" -> System.out.println("Improve sleep hygiene. Aim for 7-8 hours of sleep.");
                    case "Workout Time" -> System.out.println("Add strength training or longer workout sessions.");
                    default -> System.out.println("Keep pushing towards your goals!");
                }
            } else {
                System.out.println("Well done on completing your " + goal.getCategory() + " goal: " + goal.getDescription());
            }
        }
    }
}

