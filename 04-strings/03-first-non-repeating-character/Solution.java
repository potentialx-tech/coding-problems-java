public class Solution {
    public int firstUniqChar(String s) {
        int[] counts = new int[26];
        // first pass: count every letter
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        // second pass: same order as the string
        for (int i = 0; i < s.length(); i++) {
            if (counts[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.firstUniqChar("coding"));
        System.out.println(solution.firstUniqChar("lovelycode"));
        System.out.println(solution.firstUniqChar("aabb"));
    }
}
