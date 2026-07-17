class Solution {
    public int mySqrt(int x) {
        if (x == 0 || x == 1) return x;

        int left = 1, right = x;
        int ans = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Avoid overflow by using division: mid <= x / mid instead of mid * mid <= x
            if (mid <= x / mid) {
                ans = mid;     // mid is a valid potential answer, try finding a larger one
                left = mid + 1;
            } else {
                right = mid - 1; // mid is too large
            }
        }

        return ans;
    }
}
