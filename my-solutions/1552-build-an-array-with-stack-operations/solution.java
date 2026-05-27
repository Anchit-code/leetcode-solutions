import java.util.*;

class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> list = new ArrayList<>();  // ✓ declared
        Stack<Integer> s = new Stack<>();       // ✓ typed
        int i = 0;

        for (int t = 1; t <= n && i < target.length; t++) {
            s.push(t);
            list.add("Push");           // ✓ capital P

            if (s.peek() == target[i]) {
                i++;                     // matched — keep on stack
            } else {
                s.pop();                 // ✓ no argument
                list.add("Pop");       // ✓ separate line
            }
        }

        return list;                 // ✓ returned
    }
}
