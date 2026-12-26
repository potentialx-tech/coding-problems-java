import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<String> generateDivTags(int n) {
        List<String> result = new ArrayList<>();
        backtrack(n, n, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int opening, int closing,
                           StringBuilder current, List<String> result) {
        if (closing == 0) {   // base case: full string
            result.add(current.toString());
            return;
        }
        if (opening > 0) {   // rule 1: open
            int len = current.length();
            current.append("<div>");
            backtrack(opening - 1, closing, current, result);
            current.setLength(len);   // backtracking
        }
        if (closing > opening) {   // rule 2: close only if one is open
            int len = current.length();
            current.append("</div>");
            backtrack(opening, closing - 1, current, result);
            current.setLength(len);
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.generateDivTags(1));
        System.out.println(s.generateDivTags(2));
        for (String c : s.generateDivTags(3)) System.out.println(c);
    }
}
