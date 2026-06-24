class Solution {
    public int removeDuplicates(int[] nums) {
        Stack <Integer>  s = new Stack <> ();
        s.push(nums[nums.length-1]);int k=1;
        for(int i = nums.length-2;i>=0;i--)
        {
          if(nums[i]!=s.peek())
          {
          s.push(nums[i]);
          k++;
          }
        }
        for (int i=0;i<k;i++)
        {
            nums[i]=s.pop();
        }
        return k;
    }
}
