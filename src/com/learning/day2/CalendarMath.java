package com.learning.day2;

public class CalendarMath {
    public static boolean isLeapYear(int year) {
        checkYear(year);
        return (year % 4 == 0) && (year % 100 != 0) || year % 400 == 0;
    }

    public static int daysInMonth(int year, int month) {
        checkYear(year);
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Неверное значение для месяца");
        }
        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            }
            return 28;
        }
        if (month == 11 || month == 9 || month == 6 || month == 4) {
            return 30;
        }
        return 31;
    }

    public static int countLeapYears(int fromYear, int toYear) {
        checkYear(fromYear);
        checkYear(toYear);
        if (fromYear > toYear) {
            throw new IllegalArgumentException("Год начала отсчета не может быть позже года конца отсчета");
        }
        return ((toYear / 4) + (toYear / 400) - (toYear / 100)) - (((fromYear - 1) / 4) + ((fromYear - 1) / 400) - ((fromYear - 1) / 100));
    }

    private static void checkYear(int year) {
        if (year <= 0) {
            throw new IllegalArgumentException("Неверное значение для года");
        }
    }
}