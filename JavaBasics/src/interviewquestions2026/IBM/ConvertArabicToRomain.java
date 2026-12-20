package interviewquestions2026.IBM;

public class ConvertArabicToRomain {

    public static String arabicToRoman(int num) {
        // Arrays of values and their corresponding Roman symbols (including subtractive pairs)
        int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
        String[] symbols = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

        StringBuilder roman = new StringBuilder();

        // Greedy algorithm: pick the largest possible symbol at each step
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                roman.append(symbols[i]);
                num -= values[i];
            }
        }
        return roman.toString();
    }

    public static void main(String[] args) {
        // Test cases
        int[] testNumbers = { 1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000, 1987, 2024, 3999 };
        for (int n : testNumbers) {
            System.out.println(n + " -> " + arabicToRoman(n));
        }
    }
}
