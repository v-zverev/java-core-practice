package com.learning.day2;

public class SafeCalculator {
    public static int safeAdd(int a, int b) {
        long sum = (long) a + (long) b;
        if (sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE) {
            throw new ArithmeticException("Сумма вне диапазона int");
        }
        return (int) sum;
    }

    public static int safeMultiply(int a, int b) {
        long multiply = (long) a * (long) b;
        if (multiply > Integer.MAX_VALUE || multiply < Integer.MIN_VALUE) {
            throw new ArithmeticException("Произведение вне диапазона int");
        }
        return (int) multiply;
    }

    public static double exactDivide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Деление на 0 невозможно");
        }
        return (double) dividend / (double) divisor;
    }
}
