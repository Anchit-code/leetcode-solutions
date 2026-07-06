class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        
        // Default right boundary is the end of the array
        // This handles bars that never find a smaller bar to their right.
        Arrays.fill(right, n);
        
        Stack<Integer> stack = new Stack<>();
        
        // 1. Find Next Smaller Element (Right Boundary)
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                right[stack.pop()] = i;
            }
            stack.push(i);
        }
        
        // Clear the stack so we can reuse it for the left side
        stack.clear();
        
        // 2. Find Previous Smaller Element (Left Boundary)
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            
            if (stack.isEmpty()) {
                left[i] = -1; // Stretches all the way to the left
            } else {
                left[i] = stack.peek();
            }
            stack.push(i);
        }
        
        // 3. Calculate the maximum area
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1;
            int area = heights[i] * width;
            
            if (area > maxArea) {
                maxArea = area;
            }
        }
        
        return maxArea;
    }
    
}
