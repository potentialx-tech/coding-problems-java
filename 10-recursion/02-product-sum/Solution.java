import java.util.List;

public class Solution {
    public int productSum(List<Object> array) {
        return productSum(array, 1);
    }

    @SuppressWarnings("unchecked")
    private int productSum(List<Object> array, int multiplier) {
        int sum = 0;
        for (Object element : array) {
            if (element instanceof List) {
                // one level down: depth + 1
                sum += productSum((List<Object>) element, multiplier + 1);
            } else {
                // base case: a plain integer
                sum += (Integer) element;
            }
        }
        return sum * multiplier;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        List<Object> a = List.of(1, List.of(2, 3), 4);
        List<Object> b = List.of(List.of(1, List.of(2)), 3);
        List<Object> c = List.of(2, List.of(-1, List.of(4)), 3);
        System.out.println(s.productSum(a));
        System.out.println(s.productSum(b));
        System.out.println(s.productSum(c));
    }
}
