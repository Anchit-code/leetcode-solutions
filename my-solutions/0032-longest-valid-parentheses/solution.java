class Solution {
    public int longestValidParentheses(String s) {
        int i = 0, c = 0, max = 0;
        Stack<Integer> a = new Stack<>();

        while (i < s.length()) {
            if (s.charAt(i) == '(') {

                a.push(c);
                c = 0;
            } else {
                if (a.isEmpty()) {

                    c = 0;
                } else {

                    c = c + 2 + a.pop();

                    if (c > max) {
                        max = c;
                    }
                }
            }
            i++;
        }

        return max;
    }
}
