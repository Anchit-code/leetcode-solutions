class Solution {
    public int evalRPN(String[] tokens) {
        Stack <Integer> s = new Stack <> ();
        int g=0,h=0;
        for(int i=0;i<tokens.length;i++)
        {
            if("+-*/".indexOf((tokens[i]))== -1)
            {
                s.push((Integer.parseInt(tokens[i])));
            }
            else
            {
                g=s.pop();
                h=s.pop();
                if(tokens[i].equals("+"))
                s.push(h+g);
                else if(tokens[i].equals("-"))
                s.push(h-g);
                else if(tokens[i].equals("*"))
                s.push(h*g);
                else if(tokens[i].equals("/"))
                s.push(h/g);
                
            }

        }
        return(s.peek());
    }
}
