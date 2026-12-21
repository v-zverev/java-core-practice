package com.learning.day4;

public class Day4Test {
    public static void main(String[] args) {
        testLoadPeaks();
        testDeviceId();
        testCommandLine();
    }

    private static void testLoadPeaks() {
        System.out.println(LoadPeaks.strongestPeak(new int[]{4, 9, 3, 12, 6}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{2, 5, 1, 5, 2}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{-8, -2, -12, -30, -9}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{1, 7, 7, 7, 2}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{9, 1, 8}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{2, 1}));
        System.out.println(LoadPeaks.strongestPeak(new int[]{}));
        try {
            System.out.println(LoadPeaks.strongestPeak(null));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
    }

    private static void testDeviceId() {
        System.out.println(DeviceId.isValid("node-2-b"));
        System.out.println(DeviceId.isValid("ab"));
        System.out.println(DeviceId.isValid("Abc"));
        System.out.println(DeviceId.isValid("-ab"));
        System.out.println(DeviceId.isValid("a--z"));
        System.out.println(DeviceId.isValid("a b"));
        System.out.println(DeviceId.isValid(null));
    }

    private static void testCommandLine() {
        System.out.println(CommandLine.normalize(" SET\t    temp 21      "));
        System.out.println(CommandLine.normalize("\tPING\t"));
        System.out.println(CommandLine.normalize("a\t\tb c-d!"));
        System.out.println(CommandLine.normalize(""));
        System.out.println(CommandLine.normalize("\t\t\t\t\t\t\t            "));
        try {
            CommandLine.normalize("ok\nx");
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
    }
}
