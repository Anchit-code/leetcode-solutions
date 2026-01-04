class Solution {
    public int majorityElement(int[] nums) {
        int t = 0,c=0;int n = nums.length;
        for(int i=0;i<n;i++)
        {
         t=nums[i];
         for(int j=0;j<n;j++)
         {
            if (t==nums[j])
            c++;
         }
         if (c>n/2)
         return t;
         else
         c=0;
        }
        return -1;
    }
}
