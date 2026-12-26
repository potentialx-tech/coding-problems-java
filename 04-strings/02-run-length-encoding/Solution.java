public class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int read = 0;
        while (read < chars.length) {
            char current = chars[read];
            int start = read;
            // skip the whole run of the same char
            while (read < chars.length && chars[read] == current) {
                read++;
            }
            int count = read - start;
            chars[write++] = current;
            if (count > 1) {
                // one digit per cell: 12 -> '1', '2'
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }
        return write;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] examples = {"aabbccc", "a", "abbbbbbbbbbbb"};
        for (String e : examples) {
            char[] chars = e.toCharArray();
            int n = solution.compress(chars);
            System.out.println(n + " " + new String(chars, 0, n));
        }
    }
}
