# Fitness Tracker (Java)

A Java app for tracking fitness goals and daily habits. It has a full console version and a small Swing window version. It was a university group project for practising object-oriented programming.

## Features

- Create users and log in with a user ID
- Set goals with a target, a deadline and a progress bar
- Log calories, workouts, food, water, sleep, mood and activities
- Calculate BMI and show simple recommendations

## Window version

![Swing windows](images/gui.png)

The window version can create users, log in and add goals. Goal progress is still printed in the console.

## Concepts used

- Abstract class and inheritance: `User` extends `Person`
- Encapsulation: private fields with getters and setters
- Collections: `ArrayList` and `HashMap`

## My role

I wrote code, tested the project and fixed bugs.

## How to run

You need Java 14 or newer.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out FitnessTrackerApp      # console version
java -cp out FitnessTrackerAppGUI   # window version
```

## Example

```text
--- Fitness Goals ---
Category: Calories
[Calories] Goal: Burn 500 kcal | Deadline: 2027-01-31
Progress: 50%
[=====     ]
```

## Limitations

- Data is kept in memory and is lost when the app closes
- Typing text where a number is expected stops the program

## Next steps

- Add the remaining console features to the window version
- Save user data to a file or database
- Handle wrong input
- Add unit tests