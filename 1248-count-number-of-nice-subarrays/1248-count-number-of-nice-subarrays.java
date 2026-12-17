class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k-1);
    }

    private int atMost(int[] nums, int k){
        if(k<0)return 0;

        int left=0;
        int oddCount=0;
        int totalSubArrays=0;

        for(int right=0;right<nums.length;right++){
            if(nums[right]%2!=0){
                oddCount++;
            }

            while(oddCount>k){
                if(nums[left]%2!=0){
                    oddCount--;
                }
                left++;
            }

            totalSubArrays+=(right-left+1);
        }

        return totalSubArrays;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna