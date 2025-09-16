import java.util.Scanner;
import java.util.Set;
//Roman to integer
public class Question_1 {

    private static final Set<Character> acceptedChars = Set.of('I', 'V', 'X', 'L', 'C', 'D', 'M');
    private static final char[] ROMAN_CHARS = {'I', 'V', 'X', 'L', 'C', 'D', 'M'};
    private static final int[] ROMAN_VALUES = {1, 5, 10, 50, 100, 500, 1000};

    public static int getRomanValue(char romanChar) {
        for (int i = 0; i < ROMAN_CHARS.length; i++) {
            if (ROMAN_CHARS[i] == romanChar) {
                return ROMAN_VALUES[i];
            }
        }
        throw new IllegalArgumentException("Invalid Roman numeral character: " + romanChar);
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        romanToInt(s);
        // System.out.println(s);
        in.close();
    }
    private static boolean isAcceptedChar(char c) {
        return acceptedChars.contains(c);
    }

    public static boolean hasOnlyAcceptedChars(char[] input) {
        for (char c : input) {
            if (!isAcceptedChar(c)) {
                return false;
            }
        }
        return true;
    }
    public static int romanToInt(String s) {
        char[] romanArr = s.toUpperCase().toCharArray();
        if ( s.length() >= 1 && s.length() <= 15 && hasOnlyAcceptedChars(romanArr)) {
            System.out.println("valid");
            for (char c : romanArr) {
                System.out.println(getRomanValue(c));;
            }
        } else {
            System.out.println("invalid");
        }
        
        return 0;
    }
}
