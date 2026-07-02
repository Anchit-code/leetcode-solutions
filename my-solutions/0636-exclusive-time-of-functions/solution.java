import java.util.List;
import java.util.Deque;
import java.util.ArrayDeque;

class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] res = new int[n];
        
        // ArrayDeque is faster than Stack in Java
        Deque<Integer> stack = new ArrayDeque<>();
        int prevTime = 0;

        for (String log : logs) {
            // Parse the log string
            String[] parts = log.split(":");
            int fnId = Integer.parseInt(parts[0]);
            String action = parts[1];
            int timestamp = Integer.parseInt(parts[2]);

            if (action.equals("start")) {
                // If a function is already running, pause it and add its execution time
                if (!stack.isEmpty()) {
                    res[stack.peek()] += timestamp - prevTime;
                }
                
                // Push the new function onto the stack and update prevTime
                stack.push(fnId);
                prevTime = timestamp;
                
            } else { // action.equals("end")
                // The current function finishes, pop it and add its execution time
                res[stack.pop()] += timestamp - prevTime + 1;
                
                // Update prevTime to the start of the next timestamp
                prevTime = timestamp + 1;
            }
        }

        return res;
    }
}
