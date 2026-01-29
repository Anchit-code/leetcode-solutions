import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        
        // 1. Copy to temp list
        for (int num : nums) {
            temp.add(num);
        }
        
        // 2. Sort the list
        Collections.sort(temp);
        
        int k = 1; // The number we are currently looking for
        int i = 0; // Pointer for the temp list
        int n = nums.length;

        while (k <= n) {
            // If the current number in temp matches k, we found it!
            if (i < n && temp.get(i) == k) {
                // Move i past all duplicates of this number
                while (i < n && temp.get(i) == k) {
                    i++;
                }
                k++; // Move to look for the next expected number
            } else {
                // If temp[i] is greater than k (or we ran out of numbers), 
                // k is missing.
                list.add(k);
                k++; 
            }
        }
        
        return list;
    }
}
