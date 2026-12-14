class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] answer=new int[n];

        Deque<Integer> stack=new ArrayDeque<>();

        for(int i =0;i<n;i++){
            int currentDay=temperatures[i];

            while(!stack.isEmpty() && currentDay > temperatures[stack.peek()]){
                int prevDay=stack.pop();
                answer[prevDay]=i-prevDay;
            }

            stack.push(i);
        }
        return answer;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna