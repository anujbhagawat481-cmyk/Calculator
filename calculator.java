import java.util.Scanner;
public class Calculator {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 boolean continueCalculation = true;
 System.out.println("=== Welcome to Java Calculator ===");
 while (continueCalculation) {
 try {
 // Capture first number
 System.out.print("Enter first number: ");
 double num1 = Double.parseDouble(scanner.nextLine());
 // Capture operator
 System.out.print("Enter operator (+, -, *, /, %, ^): ");
 char operator = scanner.nextLine().charAt(0);
 // Capture second number
 System.out.print("Enter second number: ");
 double num2 = Double.parseDouble(scanner.nextLine());
 double result;
 // Perform operation using conditional logic
 switch (operator) {
 case '+':
 result = num1 + num2;
 System.out.println("Result: " + result);
 break;
 case '-':
 result = num1 - num2;
 System.out.println("Result: " + result);
 break;
 case '*':
 result = num1 * num2;
 System.out.println("Result: " + result);
 break;
 case '/':
 if (num2 == 0) {
 System.out.println("Error: Division by zero is not allowed.");
 } else {
 result = num1 / num2;
 System.out.println("Result: " + result);
 }
 break;
 case '%':
 if (num2 == 0) {
 System.out.println("Error: Modulus by zero is not allowed.");
 } else {
 result = num1 % num2;
 System.out.println("Result: " + result);}
 break;
 case '^':
 result = Math.pow(num1, num2);
 System.out.println("Result: " + result);
 break;
 default:
 System.out.println("Error: Invalid operator.");
 }
 } catch (NumberFormatException e) {
 System.out.println("Error: Invalid numeric input.");
 } catch (Exception e) {
 System.out.println("Unexpected error: " + e.getMessage());
 }
 // Ask if user wants to continue
 System.out.print("Do you want to perform another operation? (y/n): ");
 String choice = scanner.nextLine().trim().toLowerCase();
 if (!choice.equals("y")) {
 continueCalculation = false;
 System.out.println("Thank you for using Java Calculator. Goodbye!");
 }
 }
 scanner.close();
 }
}