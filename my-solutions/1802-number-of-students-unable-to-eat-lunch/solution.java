class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> std = new ArrayDeque<> ();
        Queue<Integer> snd = new ArrayDeque<> ();
        int c=0, l=students.length;
        for(int i=0;i<students.length;i++)
        {
         std.offer(students[i]);
         snd.offer(sandwiches[i]);
        }
        while(c<l)
        {
            if(snd.peek()!=std.peek())
            {
             c++;
             std.offer(std.poll());
            }
            else
            {
                c=0;
                l--;
                std.poll();
                snd.poll();
            }
        }
        return (std.size());
    }
}
