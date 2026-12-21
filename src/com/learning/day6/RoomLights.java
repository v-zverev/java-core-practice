package com.learning.day6;

public class RoomLights {
    private final SmartLamp main;
    private final SmartLamp desk;
    private LightPreset previousPreset;
    private boolean undoFlag;

    public RoomLights(SmartLamp main, SmartLamp desk) {
        if (main == null || desk == null || main == desk) {
            throw new IllegalArgumentException("Lamps can't be NULL, and be in two places at the same time!");
        }
        this.main = main;
        this.desk = desk;
    }

    public LightPreset snapshot() {
        return new LightPreset(main.getBrightness(), desk.getBrightness());
    }

    public void apply(LightPreset preset) {
        if (preset == null) {
            throw new IllegalArgumentException("Preset can't be NULL!");
        }
        previousPreset = new LightPreset(main.getBrightness(), desk.getBrightness());
        main.setBrightness(preset.getMainBrightness());
        desk.setBrightness(preset.getDeskBrightness());
        undoFlag = true;
    }

    public boolean undo() {
        if (!undoFlag) {
            return false;
        }
        main.setBrightness(previousPreset.getMainBrightness());
        desk.setBrightness(previousPreset.getDeskBrightness());
        undoFlag = false;
        return true;
    }
}
