class Solution {
    public double myPow(double x, int n) {
        long N = n; // Convert to long to prevent overflow on Integer.MIN_VALUE
        
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1.0;
        double currentProduct = x;
        
        while (N > 0) {
            // If N is odd, multiply the current product into our result
            if (N % 2 == 1) {
                result *= currentProduct;
            }
            
            // Square the base and halve N
            currentProduct *= currentProduct;
            N /= 2;
        }
        
        return result;
    }
}
