package com.learning.day5;

public class Day5Test {
    public static void main(String[] args) {
        testStockReserve();
        testStatusLog();
        testWeekOneCheck();
    }

    private static void testStockReserve() {
        System.out.println(StockReserve.minimumStart(new int[] {4, -7, 2, -6, 8}));
        System.out.println(StockReserve.minimumStart(new int[] {-5, 10, -9}));
        System.out.println(StockReserve.minimumStart(new int[] {2, -5, 3}));
        System.out.println(StockReserve.minimumStart(new int[] {3, 2, -5}));
        System.out.println(StockReserve.minimumStart(new int[] {Integer.MIN_VALUE}));
        System.out.println(StockReserve.minimumStart(new int[] {-3, -2, -5}));
        System.out.println(StockReserve.minimumStart(new int[] {3, 2, 5}));
    }

    private static void testStatusLog() {
        System.out.println(StatusLog.pack(new String[] {"OK"}));
        System.out.println(StatusLog.pack(new String[] {"OK", "WARN", "OK"}));
        System.out.println(StatusLog.pack(new String[] {"OK", "OK", "FAIL", "WARN", "WARN"}));
        System.out.println(StatusLog.pack(new String[] {"OK", new String("OK")}));
        try {
            System.out.println(StatusLog.pack(new String[]{"OK", null}));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            System.out.println(StatusLog.pack(new String[]{"OK", "NOT_OK", "FAIL"}));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(StatusLog.pack(new String[] {"OK", "OK", "OK", "OK", "OK", "OK", "OK", "OK", "OK", "OK", "OK", "OK"}));
    }

    private static void testWeekOneCheck() {
        System.out.println(WeekOneCheck.countEnabled(new int[] {1, 0, -1}, 31));
        System.out.println(WeekOneCheck.countEnabled(new int[] {0, 1, 2, 3, 7}, 1));
        System.out.println(WeekOneCheck.countEnabled(new int[] {1, 3, 5, 9, 17}, 0));
        System.out.println(WeekOneCheck.countEnabled(new int[] {-1, 0, Integer.MIN_VALUE}, 31));
        System.out.println(WeekOneCheck.countEnabled(new int[] {}, 0));
        System.out.println(WeekOneCheck.countEnabled(new int[] {13, 17, -8, 11, -65, -48, -12}, 1));

        System.out.println(WeekOneCheck.isMirror("ABBA"));
        System.out.println(WeekOneCheck.isMirror("Aa"));
        System.out.println(WeekOneCheck.isMirror("9876556789"));
        System.out.println(WeekOneCheck.isMirror("9876666689"));
        System.out.println(WeekOneCheck.isMirror(""));

        System.out.println(WeekOneCheck.firstMismatch(new int[] {5, 1, 7}, new int[] {5, 9, 7}));
        System.out.println(WeekOneCheck.firstMismatch(new int[] {3, 4}, new int[] {3, 4, 8}));
        System.out.println(WeekOneCheck.firstMismatch(new int[] {}, new int[] {}));
        System.out.println(WeekOneCheck.firstMismatch(new int[] {1, 1, 2, 3, 4, 1}, new int[] {1, 1, 2, 3, 4, 1}));
    }
}
