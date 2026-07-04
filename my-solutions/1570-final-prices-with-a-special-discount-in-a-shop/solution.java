class Solution {
    public int[] finalPrices(int[] prices) {
        int answer[] = new int[prices.length];
        Stack <Integer> s= new Stack <> ();int pi=0;
        answer =Arrays.copyOf(prices,prices.length);
        for(int i=0;i<prices.length;i++)
        {
            
            while( !s.isEmpty() && prices[s.peek()]>= prices[i])
            {
             pi= s.pop();
             answer[pi]=prices[pi]-prices[i];
            }
            
            
            s.push(i);
        }
        return answer;
    }
}
