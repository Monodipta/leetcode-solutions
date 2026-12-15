class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer,Integer> freq = new HashMap<>();

        int operations=0;

        for(int num : nums){
            int compliment  = k - num;

            if(freq.getOrDefault(compliment,0)>0){
                operations++;
                freq.put(compliment,freq.get(compliment)-1);
            }else{
                freq.put(num,freq.getOrDefault(num,0)+1);
            }
        }
        return operations;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna