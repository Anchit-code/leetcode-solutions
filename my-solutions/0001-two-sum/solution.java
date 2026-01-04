class Solution {
    public int[] twoSum(int[] nums, int target) { 
        int s=0,t=0;
        for(int i=0;i< nums.length; i++)
        {    t=nums[i];
            for(int j=i+1;j<nums.length;j++)
            { 
               s=t+nums[j];
               if(s==target)
               return new int[] {i, j}; 
            }
        }
        return new int[] {-1,-1};
    }
}
