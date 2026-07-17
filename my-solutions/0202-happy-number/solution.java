class Solution {
    public boolean isHappy(int n) {
        // Run until n hits 1 (Happy) or enters the unhappy loop at 4
        while (n != 1 && n != 4) {
            n = happy(n);
        }
        
        return n == 1;
    }

    public int happy(int x) {
        int d = 0, s = 0;
        while (x > 0) {
            d = x % 10;
            s += d * d;
            x = x / 10;
        }
        return s;
    }
}
