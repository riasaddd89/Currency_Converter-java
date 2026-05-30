// CurrencyConverter.java
// Handles all conversion logic

import java.util.HashMap;

public class CurrencyConverter {

    private HashMap<String, Currency> currencies;

    public CurrencyConverter() {
        currencies = new HashMap<>();
        loadCurrencies();
    }

    private void loadCurrencies() {
        currencies.put("USD", new Currency("USD", "US Dollar",         1.0));
        currencies.put("INR", new Currency("INR", "Indian Rupee",      83.5));
        currencies.put("EUR", new Currency("EUR", "Euro",              0.92));
        currencies.put("GBP", new Currency("GBP", "British Pound",     0.79));
        currencies.put("JPY", new Currency("JPY", "Japanese Yen",      149.5));
        currencies.put("AED", new Currency("AED", "UAE Dirham",        3.67));
        currencies.put("CAD", new Currency("CAD", "Canadian Dollar",   1.36));
    }

    // Main conversion method
    public double convert(String fromCode, String toCode, double amount) {
        Currency from = currencies.get(fromCode.toUpperCase());
        Currency to   = currencies.get(toCode.toUpperCase());

        if (from == null || to == null) {
            throw new IllegalArgumentException("Invalid currency code.");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }

        // Convert: source -> USD -> target
        double inUSD  = amount / from.getRateToUSD();
        double result = inUSD * to.getRateToUSD();
        return result;
    }

    public boolean isValidCode(String code) {
        return currencies.containsKey(code.toUpperCase());
    }

    // Print all available currencies
    public void showCurrencies() {
        System.out.println("\nAvailable Currencies:");
        System.out.println("----------------------");
        for (Currency c : currencies.values()) {
            System.out.println("  " + c);
        }
        System.out.println();
    }
}