package club.model;
public class InvalidDurationException extends RuntimeException {

    public InvalidDurationException(int m) {
        super("Invalid duration: " + m + " (allowed 1 to 24)");
    }
}

