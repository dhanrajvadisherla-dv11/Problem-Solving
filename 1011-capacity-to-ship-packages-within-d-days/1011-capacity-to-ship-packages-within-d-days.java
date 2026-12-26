class Solution {

    public int shipWithinDays(int[] weights, int days) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum capacity
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int daysReq = findDays(weights, mid);

            if (daysReq <= days) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public int findDays(int[] weights, int cap) {

        int days = 1;
        int load = 0;

        for (int i = 0; i < weights.length; i++) {

            if (load + weights[i] > cap) {
                days++;
                load = weights[i];
            }
            else {
                load += weights[i];
            }
        }

        return days;
    }
}