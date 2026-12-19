import java.util.regex.Pattern;

class InvalidIPException extends Exception {
    public InvalidIPException(String message) {
        super(message);
    }
}

class IPv4Validator {

    private static final String IPV4_REGEX =
            "^((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.){3}"
          + "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])$";

    public static void log(String message) {
        System.out.println("[LOG] " + message);
    }

    public static void validateIP(String ip) throws InvalidIPException {

        log("Validating IP Address: " + ip);

        if (!Pattern.matches(IPV4_REGEX, ip)) {
            throw new InvalidIPException("Invalid IPv4 Address: " + ip);
        }

        log("IPv4 Address is valid.");
    }
}

public class IPV4Demo {

    public static void main(String[] args) {

        String ip1 = "192.168.1.1";
        String ip2 = "256.100.10.1";

        try {
            IPv4Validator.validateIP(ip1);
        } catch (InvalidIPException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            IPv4Validator.validateIP(ip2);
        } catch (InvalidIPException e) {
            System.out.println(e.getMessage());
        }
    }
}