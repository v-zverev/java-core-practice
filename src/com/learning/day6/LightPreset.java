package com.learning.day6;

public class LightPreset {
    private final int mainBrightness;
    private final int deskBrightness;

    public LightPreset(int brightness) {
        this(brightness, brightness);
    }

    public LightPreset(int mainBrightness, int deskBrightness) {
        if (mainBrightness < 0
                || mainBrightness > 100
                || deskBrightness < 0
                || deskBrightness > 100) {
            throw new IllegalArgumentException("Brightness can't be < 0 or > 100!");
        }
        this.mainBrightness = mainBrightness;
        this.deskBrightness = deskBrightness;
    }

    public int getMainBrightness() {
        return mainBrightness;
    }

    public int getDeskBrightness() {
        return deskBrightness;
    }

    public boolean isDark() {
        return (mainBrightness == 0) && (deskBrightness == 0);
    }

    public LightPreset reversed() {
        return new LightPreset(deskBrightness, mainBrightness);
    }
}
