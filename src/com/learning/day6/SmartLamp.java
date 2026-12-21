package com.learning.day6;

public class SmartLamp {
    private final String name;
    private int brightness;

    public SmartLamp(String name, int brightness) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name of lamp can't be empty!");
        }
        this.name = name;
        setBrightness(brightness);
    }

    public void setBrightness(int brightness) {
        if (brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Brightness can't be < 0 or > 100!");
        }
        this.brightness = brightness;
    }

    public String getName() {
        return this.name;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public boolean isOn() {
        return brightness != 0;
    }

    public void turnOff() {
        brightness = 0;
    }

    public void changeBy(int delta) {
        int expectedBrightness = brightness + delta;
        if (((delta > 0) && (expectedBrightness < 0)) || (expectedBrightness > 100)) {
            brightness = 100;
        } else if (expectedBrightness < 0) {
            brightness = 0;
        } else {
            brightness = expectedBrightness;
        }
    }
}
