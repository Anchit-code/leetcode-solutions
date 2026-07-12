class Solution {
    public void reverseString(char[] s) {
        int l = (s.length/2);char t=' ';
        for(int i=0;i<l;i++)
        {
            t=s[i];
            s[i]=s[s.length-1-i];
            s[s.length-1-i]=t;
        }
    }
}
