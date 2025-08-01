
/*
 * TemperatureConverter.java
 * 
 * Purpose: Convert Fahrenheit to Celsius using arithmetic operations.
 * Also includes user interaction, input validation, and optional conversions.
 * 
 * Concepts Covered:
 * - Variable Declaration and Initialization
 * - Arithmetic Operations and Operator Precedence
 * - Formatted Output using printf
 * - Input Handling with Scanner
 * - Input Validation
 * - Reverse and Kelvin Conversion
 * - Optional: Looping for multiple conversions
 */

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        // Fixed value conversion
        double fahrenheit = 98.6;
        double celsius = (fahrenheit - 32) * 5 / 9.0;
        System.out.printf("[Fixed Value] %.2f°F = %.2f°C
", fahrenheit, celsius);

        // Create scanner object for user input
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter temperature in Fahrenheit: ");
            double userFahrenheit = scanner.nextDouble();

            // Input validation for Absolute Zero (-459.67°F)
            if (userFahrenheit < -459.67) {
                System.out.println("Invalid input: Absolute zero exceeded.");
                continue;
            }

            // Fahrenheit to Celsius
            double userCelsius = (userFahrenheit - 32) * 5 / 9.0;
            System.out.printf("[User Input] %.2f°F = %.2f°C\n", userFahrenheit, userCelsius);

            // Celsius to Fahrenheit (Reverse)
            double reverseFahrenheit = (userCelsius * 9 / 5.0) + 32;
            System.out.printf("[Reverse Conversion] %.2f°C = %.2f°F\n", userCelsius, reverseFahrenheit);

            // Fahrenheit to Kelvin
            double kelvin = userCelsius + 273.15;
            System.out.printf("[Kelvin Conversion] %.2f°F = %.2fK\n", userFahrenheit, kelvin);

            // Ask user if they want to convert another temperature
            System.out.print("Convert another? (y/n): ");
            String choice = scanner.next();
            if (!choice.equalsIgnoreCase("y")) {
                break;
            }
        }

        scanner.close(); // Close scanner to release resources
    }
}
