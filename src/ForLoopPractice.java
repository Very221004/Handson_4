/**
 * Hands-On Practice: For Loop
 *
 * LEARNING OBJECTIVES:
 * 1. Understand for loop syntax and components
 * 2. Practice initialization, condition, and increment
 * 3. Learn different for loop patterns
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Experiment with different increment patterns
 */

public class ForLoopPractice {
    public static void main(String[] args) {
        System.out.println("=== FOR LOOP EXERCISES ===\\n");

        // TODO 1: Basic Do-While Count
        // Write a do-while loop to print numbers 1 to 5
        System.out.println("TODO 1: Count 1 to 5");
        int count = 1;
        do {
            System.out.print(count + " ");
            count++;
        } while (count <= 5);

        System.out.println();

        // TODO 2: Menu Simulation
        // Write a do-while loop to simulate a menu that runs at least once
        // Print "Menu: 1. Start 2. Exit" and set choice = 2 to exit
        System.out.println("TODO 2: Menu simulation");
        int choice = 1;
        do {
            System.out.println("Menu: 1. Start 2. Exit");
            choice = 2; // langsung set exit agar berhenti
        } while (choice != 2);

        System.out.println();

        // TODO 3: Input Validation Simulation
        // Write a do-while loop to simulate input validation
        // Start with invalid input, then make it valid
        System.out.println("TODO 3: Input validation simulation");
        int inputValue = -1; // Start with invalid
        int attempts = 0;
        do {
            attempts++;
            if (attempts == 2) {
                inputValue = 7; // buat valid di percobaan kedua
            }
            System.out.println("Attempt " + attempts + ": inputValue = " + inputValue);
        } while (inputValue < 1 || inputValue > 10);

        System.out.println("Valid input accepted: " + inputValue);
        System.out.println();

        // TODO 4: At Least Once Execution
        // Write a do-while that demonstrates execution even when condition is false
        System.out.println("TODO 4: Executes even when condition is false");
        boolean condition = false;
        do {
            System.out.println("This runs even though condition is false");
        } while (condition);

        System.out.println();

        // TODO 5: Sum Until Zero
        // Write a do-while to add numbers until you encounter zero
        // Use array: {5, 3, 8, 2, 0, 7, 1}
        System.out.println("TODO 5: Sum until zero");
        int[] numbers = {5, 3, 8, 2, 0, 7, 1};
        int index = 0;
        int sum = 0;
        do {
            if (numbers[index] == 0) break;
            sum += numbers[index];
            index++;
        } while (index < numbers.length);

        System.out.println("Sum until zero: " + sum);
        System.out.println();

        // TODO 6: Reverse Number
        // Write a do-while to reverse digits of number 12345
        System.out.println("TODO 6: Reverse number 12345");
        int number = 12345;
        int reversed = 0;
        do {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        } while (number > 0);

        System.out.println("Reversed: " + reversed);
        System.out.println();

        // TODO 7: Find Character
        // Write a do-while to find first occurrence of 'a' in "programming"
        System.out.println("TODO 7: Find 'a' in 'programming'");
        String text = "programming";
        int charIndex = 0;
        char target = 'a';
        do {
            if (text.charAt(charIndex) == target) {
                break;
            }
            charIndex++;
        } while (charIndex < text.length());

        System.out.println("Found 'a' at index: " + charIndex);
        System.out.println();

        // TODO 8: Countdown Timer
        // Write a do-while for countdown from 5 to 1, then print "Go!"
        System.out.println("TODO 8: Countdown timer");
        int timer = 5;
        do {
            System.out.println(timer);
            timer--;
        } while (timer > 0);

        System.out.println("Go!");
        System.out.println();

        // TODO 9: Password Attempts
        // Write a do-while to simulate password attempts (max 3 tries)
        System.out.println("TODO 9: Password attempts simulation");
        String correctPassword = "secret123";
        String enteredPassword = "wrong"; // Start with wrong password
        int attemptCount = 0;
        int maxAttempts = 3;
        do {
            attemptCount++;
            System.out.println("Attempt " + attemptCount + ": enteredPassword = " + enteredPassword);
            if (attemptCount == 3) {
                enteredPassword = correctPassword; // benar di percobaan terakhir
            }
        } while (!enteredPassword.equals(correctPassword) && attemptCount < maxAttempts);

        if (enteredPassword.equals(correctPassword)) {
            System.out.println("Access granted!");
        } else {
            System.out.println("Access denied!");
        }

        System.out.println();

        // TODO 10: Game Level Completion
        // Write a do-while to simulate completing game levels
        // Start at level 1, complete levels until level 5
        System.out.println("TODO 10: Game level completion");
        int currentLevel = 1;
        int targetLevel = 5;
        do {
            System.out.println("Completed level " + currentLevel);
            currentLevel++;
        } while (currentLevel <= targetLevel);

        System.out.println("All levels completed!");
    }
}

/**
 * SYNTAX REMINDER:
 * ===============
 * for (initialization; condition; increment) {
 *     // code to repeat
 * }
 *
 * COMPONENTS:
 * - Initialization: runs once at the start (int i = 0)
 * - Condition: checked before each iteration (i < 10)
 * - Increment: runs after each iteration (i++)
 *
 * COMMON PATTERNS:
 * - for (int i = 0; i < n; i++)        // 0 to n-1
 * - for (int i = 1; i <= n; i++)       // 1 to n
 * - for (int i = n; i > 0; i--)        // n to 1 (countdown)
 * - for (int i = 0; i < array.length; i++)  // array iteration
 * - for (int i = 2; i <= n; i += 2)    // even numbers
 *
 * NESTED LOOPS:
 * for (int i = 0; i < rows; i++) {
 *     for (int j = 0; j < cols; j++) {
 *         // inner loop code
 *     }
 * }
 *
 * KEY POINTS:
 * - All three parts (init; condition; increment) are optional
 * - Variables declared in initialization are scoped to the loop
 * - Condition is checked before each iteration
 * - Increment happens after each iteration
 * - Use for loops when you know the number of iterations
 */
