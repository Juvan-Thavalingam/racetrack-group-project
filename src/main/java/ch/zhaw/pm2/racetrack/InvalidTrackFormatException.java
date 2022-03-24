package ch.zhaw.pm2.racetrack;

public class InvalidTrackFormatException extends Exception {

    private final String key; // property for diagnostic/recovery

    public InvalidTrackFormatException(String key) {
        this.key = key;
    }
    public String getKey() {
        return key;
    }

    @Override
    public String toString() {
        return "Invalid track format: '" + key +"'.";
    }
}
