public class Solution {
    public boolean isSubsequence(String s, String t) {
        // i: pointer on s, letters matched so far
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            // j always moves; i only on a match
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }
        return i == s.length();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.isSubsequence("abc", "ahbgdc"));
        System.out.println(sol.isSubsequence("axc", "ahbgdc"));
    }
}
