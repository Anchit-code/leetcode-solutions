class Solution {
    public int maximum69Number (int num) {
        String s="",t="";
         t=Integer.toString(num); int c=0; char ch=' ';
        for(int i=0;i<t.length();i++)
        {
            ch=t.charAt(i);
            if(ch=='6' && c==0)
            {
              c=1;
              s=s+"9";
            }
            else
            {
                s=s+ch;
            }
        }
        num=Integer.parseInt(s);
        return num;
        
    }
}
