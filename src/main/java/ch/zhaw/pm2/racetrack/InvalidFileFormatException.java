package ch.zhaw.pm2.racetrack;

public class InvalidFileFormatException extends Exception {

    private final String key; // property for diagnostic/recovery

    public InvalidFileFormatException(String key) {
        this.key = key;
    }
    public String getKey() {
        return key;
    }

    @Override
    public String toString() {
        return "Invalid file format: '" + key +"'.";
    }
}
