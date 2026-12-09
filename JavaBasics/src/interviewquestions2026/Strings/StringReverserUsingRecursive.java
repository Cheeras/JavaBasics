package interviewquestions2026.Strings;

public class StringReverserUsingRecursive {

    public static String reverseRecursively(String str) {
        // Base case: empty string or single character
        if (str == null || str.length() <= 1) {
            return str;
        }
        // Recursive case: reverse the rest + first character at the end
        return reverseRecursively(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        String str = "Quality Engineering";
        System.out.println(reverseRecursively(str));

    }
    
}
