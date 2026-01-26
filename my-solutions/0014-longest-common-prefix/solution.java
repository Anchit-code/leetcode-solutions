class Solution {
    public String longestCommonPrefix(String[] strs) {
        int k=strs[0].length();
         for(int i=0;i<strs.length;i++)
         {
            if(strs[i].length()<k)
            k=strs[i].length();
         }
         int flag=0;
         while(k>0)
         {
             for(int i=0;i<strs.length;i++)
             {
                if(!((strs[i].substring(0,k)).equals(strs[0].substring(0,k))))
                flag++;
             }
             if(flag!=0)
             {
                k--;
                flag=0;
             }
             else
             {
                return (strs[0].substring(0,k));
             }
         }
        return "";
    }
}
