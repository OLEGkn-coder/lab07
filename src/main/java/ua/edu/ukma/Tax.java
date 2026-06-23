package ua.edu.ukma;

public class Tax {
    public double calculate(double amount) {
        if (amount <= 100) {
            return 0;
        } else if (amount <= 1000) {
            return amount * 0.01;
        } else {
            return amount * 0.02;
        }
    }
}
