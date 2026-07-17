class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        String n="",d=Integer.toString(digit);
        int count =0;
        for(int i=0;i<nums.length;i++)
        {
          n=Integer.toString(nums[i]);
        
          count += n.length() - n.replace(d, "").length();  
        }
        return count;
    }
}
