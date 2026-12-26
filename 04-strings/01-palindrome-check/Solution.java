public class Solution {
    public static boolean isPalindrome(String s) {
        // i from the start, j from the end
        int i = 0, j = s.length() - 1;
        while (i < j) {
            // skip anything that is not a letter or digit
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
                i++;
            }
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            }
            char a = Character.toLowerCase(s.charAt(i));
            char b = Character.toLowerCase(s.charAt(j));
            if (a != b) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Live, evil"));
        System.out.println(isPalindrome("Live, veil"));
    }
}
