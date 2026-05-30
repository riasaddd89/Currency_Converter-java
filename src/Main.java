import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("============================");
        System.out.println("   Currency Converter App   ");
        System.out.println("============================");

        boolean running = true;

        while (running) {
            // Show menu
            System.out.println("\n--- MENU ---");
            System.out.println("1. Convert currency");
            System.out.println("2. Show all currencies");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    // Show available currencies first
                    converter.showCurrencies();

                    // Get FROM currency
                    System.out.print("Enter FROM currency code (e.g. USD): ");
                    String fromCode = sc.nextLine().trim().toUpperCase();

                    if (!converter.isValidCode(fromCode)) {
                        System.out.println("Invalid currency code. Please try again.");
                        break;
                    }
                    // Get TO currency
                    System.out.print("Enter TO currency code (e.g. INR): ");
                    String toCode = sc.nextLine().trim().toUpperCase();
                    if (!converter.isValidCode(toCode)) {
                        System.out.println("Invalid currency code. Please try again.");
                        break;
                    }

                    // Get amount
                    System.out.print("Enter amount: ");
                    String amountInput = sc.nextLine().trim();

                    double amount;
                    try {
                        amount = Double.parseDouble(amountInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a number.");
                        break;
                    }
                    // Do the conversion
                    try {
                        double result = converter.convert(fromCode, toCode, amount);
                        double rate   = converter.convert(fromCode, toCode, 1.0);

                        System.out.println("\n--- RESULT ---");
                        System.out.printf("%.2f %s  =  %.2f %s%n", amount, fromCode, result, toCode);
                        System.out.printf("(1 %s = %.4f %s)%n", fromCode, rate, toCode);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    converter.showCurrencies();
                    break;

                case "3":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 3.");
            }
        }
        sc.close();
    }
}

