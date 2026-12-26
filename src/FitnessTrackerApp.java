import java.util.*;
import java.time.LocalDate;

public class FitnessTrackerApp {
    private static Map<Integer, User> userDatabase = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        System.out.println("Welcome to the Fitness Tracker!");

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Create new user");
            System.out.println("2. Log in with User ID");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int mainChoice = scanner.nextInt();

            switch (mainChoice) {
                case 1 -> createNewUser();
                case 2 -> loginUser();
                case 3 -> {
                    System.out.println("Exiting Fitness Tracker. Stay healthy!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void createNewUser() {
        scanner.nextLine();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter your height (cm): ");
        double height = scanner.nextDouble();

        User newUser = new User(name, age, weight, height);
        userDatabase.put(newUser.getUserId(), newUser);
        System.out.println("User created successfully!");
        System.out.println("Your User ID is: " + newUser.getUserId());
    }

    private static void loginUser() {
        System.out.print("Enter your User ID: ");
        int userId = scanner.nextInt();

        User loggedInUser = userDatabase.get(userId);
        if (loggedInUser == null) {
            System.out.println("Invalid User ID. Please try again.");
        } else {
            System.out.println("Welcome back, " + loggedInUser.getName() + "!");
            runFitnessTracker(loggedInUser);
        }
    }

    private static void runFitnessTracker(User user) {
        while (true) {
            System.out.println("\n--- Fitness Tracker Menu ---");
            System.out.println("1. Add a Fitness Goal");
            System.out.println("2. View Fitness Goals");
            System.out.println("3. Log Calories Burned");
            System.out.println("4. Add Workout to Routine");
            System.out.println("5. View Workout Routine");
            System.out.println("6. Log Nutrition");
            System.out.println("7. View Nutrition Log");
            System.out.println("8. Log Water Intake");
            System.out.println("9. View Water Intake");
            System.out.println("10. Log Sleep Hours");
            System.out.println("11. View Sleep Hours");
            System.out.println("12. Log Mood");
            System.out.println("13. View Mood Log");
            System.out.println("14. Log Activity");
            System.out.println("15. View Activity Log");
            System.out.println("16. View BMI");
            System.out.println("17. Recommendations");
            System.out.println("18. Log WorkoutTime");
            System.out.println("19. View WorkoutTime Log");
            System.out.println("0. Log out");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    scanner.nextLine();
                    System.out.println("Choose a category for the goal:");
                    System.out.println("1. Calories");
                    System.out.println("2. Sleep Hours");
                    System.out.println("3. Workout Time");
                    System.out.println("4. Other");
                    System.out.print("Enter your choice: ");
                    int categoryChoice = scanner.nextInt();
                    scanner.nextLine();
                    String category = switch (categoryChoice) {
                        case 1 -> "Calories";
                        case 2 -> "Sleep Hours";
                        case 3 -> "Workout Time";
                        default -> "Other";
                    };

                    System.out.print("Enter goal description: ");
                    String description = scanner.nextLine();

                    System.out.print("Enter target value: ");
                    double targetValue = scanner.nextDouble();

                    System.out.print("Enter deadline (yyyy-mm-dd) or leave blank: ");
                    scanner.nextLine();
                    String deadlineInput = scanner.nextLine();
                    LocalDate deadline = deadlineInput.isEmpty() ? null : LocalDate.parse(deadlineInput);

                    user.addGoal(category, description, targetValue, deadline);
                }
                case 2 -> user.viewGoals();
                case 3 -> {
                    System.out.print("Enter calories burned: ");
                    double calories = scanner.nextDouble();
                    user.logCaloriesBurned(calories);
                }
                case 4 -> {
                    scanner.nextLine();
                    System.out.print("Enter workout: ");
                    String workout = scanner.nextLine();
                    user.addWorkout(workout);
                }
                case 5 -> user.viewWorkoutRoutine();
                case 6 -> {
                    scanner.nextLine();
                    System.out.print("Enter food item: ");
                    String foodItem = scanner.nextLine();
                    user.addNutrition(foodItem);
                }
                case 7 -> user.viewNutritionLog();
                case 8 -> {
                    System.out.print("Enter water intake (liters): ");
                    double liters = scanner.nextDouble();
                    user.logWaterIntake(liters);
                }
                case 9 -> user.viewWaterIntake();
                case 10 -> {
                    System.out.print("Enter sleep hours: ");
                    double hours = scanner.nextDouble();
                    user.logSleepHours(hours);
                }
                case 11 -> user.viewSleepHours();
                case 12 -> {
                    scanner.nextLine();
                    System.out.print("Enter mood: ");
                    String mood = scanner.nextLine();
                    user.logMood(mood);
                }
                case 13 -> user.viewMoodLog();
                case 14 -> {
                    scanner.nextLine();
                    System.out.print("Enter activity category: ");
                    String activityCategory = scanner.nextLine();
                    System.out.print("Enter activity: ");
                    String activity = scanner.nextLine();
                    user.logActivity(activityCategory, activity);
                }
                case 15 -> user.viewActivityLog();
                case 16 -> {
                    double bmi = user.calculateBMI();
                    System.out.printf("Your BMI is: %.2f\n", bmi);
                    if (bmi < 18.5) {
                        System.out.println("Underweight: Consider consulting a healthcare provider for guidance on achieving a healthy weight.");
                    } else if (bmi < 25) {
                        System.out.println("Normal weight: Keep up the good work maintaining a healthy lifestyle!");
                    } else if (bmi < 30) {
                        System.out.println("Overweight: Consider lifestyle changes to achieve a healthier weight.");
                    } else {
                        System.out.println("Obese: It's important to consult with a healthcare provider to create a plan for achieving a healthier weight.");
                    }
                }
                case 17 -> user.provideRecommendations();
                case 18 -> {
                    System.out.print("Enter workout duration (in minutes): ");
                    double minutes = scanner.nextDouble();
                    user.logWorkoutTime(minutes);
                }
                case 19 -> user.viewWorkoutTime();
                case 0 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

