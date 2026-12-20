package interviewquestions2026.IBM;

import java.util.regex.Pattern;

public class IP4Address {

    /**
     * Validates an IPv4 address using regex.
     * Rules:
     * - 4 decimal numbers separated by periods
     * - Each number is 0-255
     * - No leading zeros (except for the number 0 itself)
     */
    public static boolean isValidIPv4(String ip) {
        if (ip == null || ip.isEmpty()) {
            return false;
        }

        // Split by literal dot (escape needed); use -1 to preserve trailing empty strings
        String[] parts = ip.split("\\.", -1);
        if (parts.length != 4) {
            return false;
        }

        for (String part : parts) {
            // Check for empty part
            if (part.isEmpty()) {
                return false;
            }

            // Check for leading zeros (e.g., "01" is invalid, but "0" is valid)
            if (part.length() > 1 && part.startsWith("0")) {
                return false;
            }

            // Ensure it contains only digits
            for (int i = 0; i < part.length(); i++) {
                if (!Character.isDigit(part.charAt(i))) {
                    return false;
                }
            }

            // Parse and check range 0-255
            try {
                int num = Integer.parseInt(part);
                if (num < 0 || num > 255) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false; // Overflow or invalid number
            }
        }

        return true;
    }

    /**
     * Alternative: Regex-based validation (one-liner pattern).
     * Each octet: 0-199 | 200-249 | 250-255
     */
    private static final Pattern IPV4_PATTERN = Pattern.compile(
        "^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.){3}" +
        "(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])$"
    );

    public static boolean isValidIPv4Regex(String ip) {
        return ip != null && IPV4_PATTERN.matcher(ip).matches();
    }

    public static void main(String[] args) {
        String[] validIPs = {
            "127.0.0.1",
            "0.0.0.0",
            "255.255.255.255",
            "192.168.1.1",
            "10.20.30.40",
            "172.16.254.1"
        };

        String[] invalidIPs = {
            null,
            "",
            "256.1.2.3",        // > 255
            "1.2.3.4.5",        // 5 parts
            "1.2.3",            // 3 parts
            "01.2.3.4",         // leading zero
            "1.2.3.4.",         // trailing dot
            "abc.def.ghi.jkl",  // non-numeric
            "192.168.1.-1",     // negative
            "192.168.1.300",    // > 255
            " 192.168.1.1",     // leading space
            "192.168.1.1 "      // trailing space
        };

        System.out.println("=== Valid IPv4 Addresses ===");
        for (String ip : validIPs) {
            System.out.println(ip + " -> " + isValidIPv4(ip) + " | " + isValidIPv4Regex(ip));
        }

        System.out.println("\n=== Invalid IPv4 Addresses ===");
        for (String ip : invalidIPs) {
            System.out.println((ip == null ? "null" : "\"" + ip + "\"") +
                               " -> " + isValidIPv4(ip) + " | " + isValidIPv4Regex(ip));
        }
    }
}
