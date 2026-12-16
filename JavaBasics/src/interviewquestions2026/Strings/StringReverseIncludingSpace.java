package interviewquestions2026.Strings;

public class StringReverseIncludingSpace {
    public static void main(String[] args) {
        String input = "Java Programing";

        // Step 1: Reverse the string
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed string: " + reversed);

        // Step 2: Insert a space at the 4th position (1-based, i.e. index 3 in 0-based)
        // "gnimargorP avaJ" -> "gni margorP avaJ"
        int insertPosition = 4; // 0-based index for 4th place
        String result = reversed.substring(0, insertPosition) + " " + reversed.substring(insertPosition);
        System.out.println("Final result: " + result);
    }
}
