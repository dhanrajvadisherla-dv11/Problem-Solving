
class Solution {

    public static boolean possible(int[] arr, int days, int m, int k) {

        int count = 0;
        int noBouq = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] <= days) {
                count++;
            } else {
                noBouq += count / k;
                count = 0;
            }
        }

        noBouq += count / k;

        return noBouq >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < bloomDay.length; i++) {
            min = Math.min(min, bloomDay[i]);
            max = Math.max(max, bloomDay[i]);
        }

        // for (int i = min; i <= max; i++) {

        //     if (possible(bloomDay, i, m, k)) {
        //         return i;
        //     }
        // }
        int low = min;
        int high = max;
        boolean val = false;
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (possible(bloomDay, mid, m, k)) {
                high = mid - 1;  // Try fewer days
            } else {
                low = mid + 1;   // Need more days
            }
        }

        return low;
    }
}
