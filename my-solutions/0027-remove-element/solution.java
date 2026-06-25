class Solution {
    public int removeElement(int[] nums, int val) {
        Stack <Integer> s = new Stack <> ();int k=0;
        for(int i=nums.length -1;i>=0;i--)
        {
            if(nums[i]!=val)
            {
               s.push(nums[i]);
               k++;
            }
            
        }
        for(int i=0;i<k;i++)
        {
            nums[i]=s.pop();

        }
        return k;
    }
}
