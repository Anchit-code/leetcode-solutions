class Solution {
    // TWEAK 1: Use pointers instead of string concatenation to check palindromes
    public boolean isPalin(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        if (n <= 1) return s;

        // TWEAK 2: We start from the largest possible length (k)
        // This allows us to return immediately once we find the first palindrome
        for (int k = n; k > 0; k--) {
            for (int j = 0; j <= n - k; j++) {
                // Check if the substring from index j to j+k-1 is a palindrome
                if (isPalin(s, j, j + k - 1)) {
                    return s.substring(j, j + k);
                }
            }
        }
        return s.substring(0, 1);
    }
}
