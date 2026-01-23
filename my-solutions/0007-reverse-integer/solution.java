class Solution {
    public int reverse(int x) {
        String k=Long.toString(x); String t=""; long b=0,d=0,r=0;
        if(k.charAt(0)=='-')
        {
            t=k.substring(1);
            b=Long.parseLong(t);
            while(b>0)
            {
                d=b%10;
                r=(r*10)+d;
                b/=10;
            }
            t=Long.toString(r);
            t="-".concat(t);
            r=Long.parseLong(t);

        }
        else
        {
            b=x;
            while(b>0)
            {
                d=b%10;
                r=(r*10)+d;
                b/=10;
            }
        }
        if((r>=(long)(Math.pow(-2,31)))&&(r < (long)(Math.pow(2,31))))
        return (int)r;
        else 
        return 0;
        
        

    }
}
