class Solution {
    public boolean isPalindrome(int x) {
        String s=Integer.toString(x); char ch=' ';String w=""; 
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            w=ch+w;
        }
        if(w.equals(s))
        return true;
        else
        return false;
    }
}
