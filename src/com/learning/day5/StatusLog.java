package com.learning.day5;

public class StatusLog {
    public static String pack(String[] events) {
        if (events == null) {
            throw new IllegalArgumentException("Events array can't be NULL");
        }
        StringBuilder sb = new StringBuilder();
        if (events.length == 0){
            return sb.toString();
        }
        String previousEvent = events[0];
        for (int i = 0, eventCounter = 0; i < events.length; i++) {
            String currentEvent = events[i];
            if (currentEvent == null
                    || !currentEvent.equals("OK")
                    && !currentEvent.equals("WARN")
                    && !currentEvent.equals("FAIL")) {
                throw new IllegalArgumentException("Events can't be NULL or something except OK, WARN, FAIL");
            }
            if (currentEvent.equals(previousEvent)) {
                eventCounter++;
            } else {
                sb.append(previousEvent).append("=").append(eventCounter).append(",");
                previousEvent = currentEvent;
                eventCounter = 1;
            }
            if (i == events.length - 1) {
                sb.append(currentEvent).append("=").append(eventCounter);
            }
        }
        return sb.toString();
    }
}
