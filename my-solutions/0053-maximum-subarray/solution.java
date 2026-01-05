class Solution {
    public int maxSubArray(int[] nums) {
        int cs=nums[0]; int t=nums[0],n=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            if(cs>=0 && nums[i] <= 0)
            { if( cs>t)
               t=cs;
            if((cs+nums[i])>=0)
            cs=cs+nums[i];
            else
            cs=nums[i];
            }
             else if(cs<=0 && nums[i] >=0)
            cs=nums[i];
             else if(cs>=0 && nums[i]>=0)
            cs=cs+nums[i];
             else if(cs<=0 && nums[i]<=0)
             {
                if(cs>n)
                n=cs;
            cs=nums[i];
             }
        }
        if(cs>t && cs>n)
        return cs;
        else if(n>t && n>cs)
        return n;
        else
        return t;
    }
}
