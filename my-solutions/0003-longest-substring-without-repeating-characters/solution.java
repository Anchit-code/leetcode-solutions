class Solution {
    public int lengthOfLongestSubstring(String s) {
        String w=""; char ch=' ';int c=0,m=0,t=0,flag=0;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if(w.indexOf(ch)==-1)
            {
                w=w+ch;
                c++;
                if(t==0)
                {
                t=1;
                flag=i;
                }
            }
            else
            {
                w="";
                if(c>m)
                m=c;
                c=0;
                t=0;
                i=flag;
            }
        }
        if(m>c)
        return m;
        else
        return c;
        
    }
}
