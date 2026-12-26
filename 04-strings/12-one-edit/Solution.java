public class Solution {
    public boolean isOneEditDistance(String s, String t) {
        int m = s.length();
        int n = t.length();
        // keep s as the shorter string
        if (m > n) {
            return isOneEditDistance(t, s);
        }
        if (n - m > 1) {
            return false;
        }
        for (int i = 0; i < m; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                // first mismatch: decide which edit it was
                if (m == n) {
                    return s.regionMatches(i + 1, t, i + 1, m - i - 1);
                }
                return s.regionMatches(i, t, i + 1, m - i);
            }
        }
        return m + 1 == n;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isOneEditDistance("ab", "acb"));
        System.out.println(solution.isOneEditDistance("", ""));
        System.out.println(solution.isOneEditDistance("1203", "1213"));
    }
}
