class Solution {
    public int[] leftRightDifference(int[] nums) {
        int leftsum[] = new int[nums.length];
        int rightsum[] = new int[nums.length];
        int s=0;
        int answer[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            leftsum[i]=s;
            s+=nums[i];
        }
        s=0;
        for(int i=nums.length-1;i>=0;i--)
        {
          rightsum[i]=s;
          s+=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        {
         answer[i]=Math.abs(leftsum[i]-rightsum[i]);
        }
        return answer;
    }
}
