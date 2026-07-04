class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int answer[] = new int[temperatures.length];int pi=0;
        Stack <Integer> s= new Stack<> ();
        for(int i=0;i<temperatures.length;i++)
        {
          while(!s.isEmpty() && temperatures[s.peek()]<temperatures[i])
          {
            pi=s.pop();
            answer[pi]=i-pi;
          }
          s.push(i);
        }
        return answer;
    }
}
