package com.learning.day6;

public class Day6Test {
    public static void main(String[] args) {
        testFlagHistory();
        testSmartLamp();
        testLightPreset();
        testRoomLights();
    }

    private static void testRoomLights() {
        SmartLamp l1 = new SmartLamp("myMainLamp", 20);
        SmartLamp l2 = new SmartLamp("myDeskLamp", 70);
        RoomLights myRoom = new RoomLights(l1, l2);
        LightPreset snapLightPreset = myRoom.snapshot();
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());
        myRoom.apply(new LightPreset(80, 10));
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());
        myRoom.apply(new LightPreset(0, 0));
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());
        try {
            myRoom.apply(null);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(myRoom.undo());
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());
        System.out.println(myRoom.undo());
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());
        myRoom.apply(snapLightPreset);
        System.out.println(l1.getBrightness() + " " + l2.getBrightness());

        //Сквозной тест

        System.out.println("||||||||||||||||||||||||||||");
        SmartLamp l3 = new SmartLamp("Lamp3", 10);
        SmartLamp l4 = new SmartLamp("Lamp4", 90);
        LightPreset mainLightPreset = new LightPreset(40);
        RoomLights myRoom2 = new RoomLights(l3, l4);
        System.out.println(l3.getBrightness() + " " + l4.getBrightness());
        myRoom2.apply(mainLightPreset);
        System.out.println(l3.getBrightness() + " " + l4.getBrightness());
        l3.setBrightness(65);
        System.out.println(l3.getBrightness() + " " + l4.getBrightness());
        LightPreset snapLightPreset2 = myRoom2.snapshot();
        System.out.println(snapLightPreset2.getMainBrightness() + " " + snapLightPreset2.getDeskBrightness());
        myRoom2.apply(snapLightPreset2.reversed());
        System.out.println(l3.getBrightness() + " " + l4.getBrightness());
        myRoom2.undo();
        System.out.println(l3.getBrightness() + " " + l4.getBrightness());
    }

    private static void testLightPreset() {
        LightPreset l1 = new LightPreset(30);
        LightPreset l2 = new LightPreset(0, 75);
        LightPreset l3 = new LightPreset(0, 0);
        LightPreset l4 = new LightPreset(100, 100);
        try {
            LightPreset l5 = new LightPreset(-1, 50);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            LightPreset l6 = new LightPreset(50, 101);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        LightPreset l7 = new LightPreset(13, 56);
        System.out.println(l1.getMainBrightness() + " " + l1.getDeskBrightness());
        System.out.println(l2.getMainBrightness() + " " + l2.getDeskBrightness());
        System.out.println(l2.isDark());
        LightPreset l2Reversed = l2.reversed();
        System.out.println(l2Reversed.getMainBrightness() + " " + l2Reversed.getDeskBrightness());
        System.out.println(l2Reversed.isDark());
        LightPreset l8 = l7.reversed().reversed();
        System.out.println(l8.getMainBrightness() + " " + l8.getDeskBrightness());
        System.out.println(l7.getMainBrightness() + " " + l7.getDeskBrightness());
        System.out.println(l7 == l8);
    }

    private static void testSmartLamp() {
        SmartLamp firstSmartlamp = new SmartLamp("Lamp №1", 40);
        SmartLamp secondSmartlamp = new SmartLamp("Lamp №1", 10);
        firstSmartlamp.changeBy(80);
        System.out.println(firstSmartlamp.getBrightness());
        firstSmartlamp.changeBy(-15);
        System.out.println(firstSmartlamp.getBrightness());
        firstSmartlamp.changeBy(Integer.MAX_VALUE);
        System.out.println(firstSmartlamp.getBrightness());
        firstSmartlamp.changeBy(Integer.MIN_VALUE);
        System.out.println(firstSmartlamp.getBrightness());
        System.out.println(firstSmartlamp.isOn());
        System.out.println(secondSmartlamp.isOn());
    }

    private static void testFlagHistory() {
        System.out.println(FlagHistory.firstChange(new int[] {4, 5, 7, 3}, 2));
        System.out.println(FlagHistory.firstChange(new int[] {0, 2, 0, 2}, 1));
        System.out.println(FlagHistory.firstChange(new int[] {8, 10, 14}, 3));
        System.out.println(FlagHistory.firstChange(new int[] {0, 7, -1}, 31));
        try {
            System.out.println(FlagHistory.firstChange(new int[] {}, 32));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(FlagHistory.firstChange(new int[] {-1, -1, -1, 0, 1, 1, 1}, 31));
        System.out.println(FlagHistory.firstChange(new int[] {6, 6, 6, 6, 6}, 2));
    }
}
