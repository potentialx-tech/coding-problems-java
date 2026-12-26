public class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] letters = s.toCharArray();
        int total = 0;
        // walk from right to left, keeping a running sum
        for (int i = letters.length - 1; i >= 0; i--) {
            total = (total + shifts[i]) % 26;
            // shift the letter, wrapping from z back to a
            letters[i] = (char) ('a' + (letters[i] - 'a' + total) % 26);
        }
        return new String(letters);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.shiftingLetters("abc", new int[] {3, 5, 9}));
        System.out.println(solution.shiftingLetters("aaa", new int[] {1, 2, 3}));
    }
}
