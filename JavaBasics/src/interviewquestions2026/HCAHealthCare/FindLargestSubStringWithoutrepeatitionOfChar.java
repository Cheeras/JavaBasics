package interviewquestions2026.HCAHealthCare;

public class FindLargestSubStringWithoutrepeatitionOfChar {

    public static void main(String[] args) {
        String statement = "This Company is HCAHCAHCA";
        String longest = "";

        for (String word : statement.split(" ")) {
            String uniqueSubstring = longestSubstringWithoutRepeatingCharacters(word);
            if (uniqueSubstring.length() > longest.length()) {
                longest = uniqueSubstring;
            }
        }

        System.out.println(longest);
    }

    public static String longestSubstringWithoutRepeatingCharacters(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null");
        }

        int[] lastSeen = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < lastSeen.length; i++) {
            lastSeen[i] = -1;
        }

        int start = 0;
        int longestStart = 0;
        int longestLength = 0;

        for (int end = 0; end < value.length(); end++) {
            char current = value.charAt(end);
            if (lastSeen[current] >= start) {
                start = lastSeen[current] + 1;
            }

            int currentLength = end - start + 1;
            if (currentLength > longestLength) {
                longestStart = start;
                longestLength = currentLength;
            }

            lastSeen[current] = end;
        }

        return value.substring(longestStart, longestStart + longestLength);
    }
}