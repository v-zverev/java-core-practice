package com.learning.day2;

public class BitTools {
    public static boolean isPowerOfTwo(int value) {
        if (value <= 0) {
            return false;
        }
        return (value & (value - 1)) == 0;
    }

    public static int flipBit(int value, int bitIndex) {
        if (bitIndex < 1 || bitIndex > 32) {
            throw new IllegalArgumentException("Неверное значение бита для int");
        }
        return value ^ (1 << (bitIndex - 1));
    }
}
