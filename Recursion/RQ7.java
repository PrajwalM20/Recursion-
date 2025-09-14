import java.util.HashSet;

public class RQ7 {

    public static void subsequences(String str, int idx, String newString, HashSet<String> set) {
        // Base case
        if (idx == str.length()) {
            if (!set.contains(newString)) {
                System.out.println(newString);
                set.add(newString);
            }
            return;
        }

        // Recursive case
        char currChar = str.charAt(idx);

        // Include current character
        subsequences(str, idx + 1, newString + currChar, set);

        // Exclude current character
        subsequences(str, idx + 1, newString, set);
    }

    public static void main(String[] args) {
        String str = "aaa";
        HashSet<String> set = new HashSet<>();
        subsequences(str, 0, "", set); // Removed space from initial string
    }
}
