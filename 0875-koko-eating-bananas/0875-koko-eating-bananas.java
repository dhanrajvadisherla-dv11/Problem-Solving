
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        // Find maximum pile
        for (int num : piles) {
            high = Math.max(high, num);
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Calculate total hours
            long totalHours = 0;

            for (int i = 0; i < piles.length; i++) {
                totalHours += (piles[i] + (long)mid - 1) / mid;
            }

            // Check whether this speed works
            if (totalHours <= h) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
