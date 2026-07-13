class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int t=0;
        for(int i=0;i<tickets.length;i++)
        {
            if(i<k)
            {
                if(tickets[i]>=tickets[k])
                {
                    t+=tickets[k];
                }
                else
                {
                    t+=tickets[i];
                }
            }
            else if(i>k)
            {
                if(tickets[i]>=(tickets[k]-1))
                {
                    t+=tickets[k]-1;
                }
                else
                {
                    t+=tickets[i];
                }
            }
        }
        return(t + tickets[k]);
    }
}
