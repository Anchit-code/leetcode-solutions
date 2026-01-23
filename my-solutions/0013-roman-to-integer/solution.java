class Solution {
    public int romanToInt(String s) {
        int t=0; char ch=' ';
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if(ch=='X')
            {
                if((i + 1) < s.length() && (s.charAt(i+1))=='L')
                {
                t+=40;
                i++;
                }
                else if((i + 1) < s.length() && (s.charAt(i+1))=='C')
                {
                    t+=90;
                    i++;
                }
                else
                t+=10;
            }
            else if (ch=='I')
            {
            if((i + 1) < s.length() && (s.charAt(i+1))=='V')
                {
                t+=4;
                i++;
                }
                else if((i + 1) < s.length() && (s.charAt(i+1))=='X')
                {
                    t+=9;
                    i++;
                }
                else
                t+=1;
            }
            else if(ch=='C')
            {
            if((i + 1) < s.length() && (s.charAt(i+1))=='D')
                {
                t+=400;
                i++;
                }
                else if((i + 1) < s.length() && (s.charAt(i+1))=='M')
                {
                    t+=900;
                    i++;
                }
                else
                t+=100;
            }
            else if(ch=='V')
            t+=5;
            else if(ch=='L')
            t+=50;
            else if(ch=='D')
            t+=500;
            else if(ch=='M')
            t+=1000;
        }
         return t;

            }
        }
        
    
