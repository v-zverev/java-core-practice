package com.learning.day4;

public class DeviceId {
    public static boolean isValid(String id) {
        if (id != null && (id.length() >= 3 && (id.charAt(0) >= 'a' && id.charAt(0) <= 'z'))) {
            for (int i = 1; i < id.length(); i++) {
                char currentChar = id.charAt(i);
                if (currentChar == '-') {
                    if (i == id.length() - 1 || id.charAt(i + 1) == '-') {
                        return false;
                    }
                } else if (!((currentChar >= 'a' && currentChar <= 'z') || (currentChar >= '0' && currentChar <= '9'))) {
                    return false;
                }
            }
        } else {
            return false;
        }
        return true;
    }
}
