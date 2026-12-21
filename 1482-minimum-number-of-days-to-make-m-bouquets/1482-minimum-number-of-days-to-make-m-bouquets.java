class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
         if ((long) m * k > bloomDay.length) {
            return -1;
        }

         int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;
        for (int day : bloomDay) {
            left = Math.min(left, day);
            right = Math.max(right, day);
        }

        int ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canMake(bloomDay, m, k, mid)) {
                ans = mid;          // Record valid day
                right = mid - 1;    // Try to find an even smaller valid day
            } else {
                left = mid + 1;     // Need more days for enough flowers to bloom
            }
        }

        return ans;
    }

    private boolean canMake(int[] bloomDay, int m, int k, int day) {
        int bouquets = 0;
        int consecutiveFlowers = 0;

        for (int bloom : bloomDay) {
            if (bloom <= day) {
                consecutiveFlowers++;
                if (consecutiveFlowers == k) {
                    bouquets++;
                    consecutiveFlowers = 0; // Reset after forming a bouquet
                }
            } else {
                consecutiveFlowers = 0;     // Adjacency broken
            }
        }

        return bouquets >= m;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna