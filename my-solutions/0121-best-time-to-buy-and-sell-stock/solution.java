class Solution {
    public int maxProfit(int[] prices) {
        int d[] =new int[prices.length-1];
        int k=-1;int cs=0,max=0;
        for(int i=0;i<prices.length;i++)
        {
            if(i+1 < prices.length)
            d[++k]=prices[i+1]-prices[i];
        }
        for(int i=0;i<d.length;i++)
        {
            if(cs>=0 && d[i] <0)
            {
                if( cs+d[i] >0)
                cs+=d[i];
                else
                cs=0;
            }
            else if(cs<0 )
            {
                cs=0;
            }
            else if(cs >= 0 && d[i]>=0)
            cs+=d[i];
            if(cs > max)
            max=cs;
        }
        return max;
    }
}
