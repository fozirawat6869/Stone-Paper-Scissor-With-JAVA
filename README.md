# 🎮 Rock Paper Scissors Game (Java)

A simple console-based **Rock Paper Scissors** game built using Java. The player competes against the computer by selecting Rock, Paper, or Scissors. The computer randomly generates its choice, and the program determines the winner based on the game rules.

## ✨ Features

* User input using `Scanner`
* Random computer choice using `Random`
* Input validation for invalid inputs
* Displays both the player's and computer's choices
* Determines the winner based on Rock-Paper-Scissors rules
* Console-based interface

## 🎮 How to Play

When the program starts, it displays the following options:

```text
1 = Rock
2 = Paper
3 = Scissor
```

The player must enter one of these numbers:

* **1** → Rock
* **2** → Paper
* **3** → Scissor

The computer randomly selects one of the three choices, and the winner is determined based on the game rules.

## ✅ Input Validation

The program validates the user's input before starting the game.

### Invalid Text Input

If the user enters letters or any non-numeric value, for example:

```text
abc
```

The program displays:

```text
❌ Invalid input! You can't type letters.
```

and terminates the game.

### Invalid Number Input

If the user enters a number other than **1**, **2**, or **3**, for example:

```text
0
```

or

```text
5
```

The program displays:

```text
❌ Invalid input! You can only enter 1, 2, or 3.
```

and terminates the game.

## 🏆 Winning Rules

* Rock beats Scissor
* Paper beats Rock
* Scissor beats Paper
* If both the player and the computer choose the same option, the game ends in a draw.

## 🛠️ Technologies Used

* Java
* Scanner
* Random
* Arrays
* Conditional Statements (`if`, `else if`, `else`)

## 🚀 How to Run

1. Clone the repository.
2. Open the project in Eclipse, IntelliJ IDEA, or VS Code.
3. Compile and run the `RockPaperScissor.java` file.
4. Enter your choice (`1`, `2`, or `3`).
5. The computer will generate its choice, and the winner will be displayed.

## 📚 Concepts Practiced

* Classes and Objects
* Arrays
* Scanner
* Random
* User Input
* Input Validation
* Conditional Statements
* Basic Java Programming
