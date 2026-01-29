class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;int ans[] = new int[2];int c=0;
        while(n>0)
        {
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i]==n)
                c++;
            }
            if(c==2)
            ans[0]=n;
            if(c==0)
            ans[1]=n;
            n--;
            c=0;
        }
        return ans;
        
    }
}
