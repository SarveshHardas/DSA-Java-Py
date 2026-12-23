class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min_weight = Integer.MIN_VALUE;
        int max_weight = 0;

        for (int w : weights) {
            max_weight += w;

            if (w > min_weight) {
                min_weight = w;
            }
        }

        int beg = min_weight;
        int end = max_weight;
        int min_cap = -1;

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;

            if (isPossible(weights, mid, days)) {
                min_cap = mid;
                end = mid - 1;
            } else {
                beg = mid + 1;
            }
        }

        return min_cap;
    }

    private boolean isPossible(int[] weights, int capacity, int days){
        int requiredDays = 1;
        int curr_load = 0;

        for(int w: weights){
            if(curr_load + w > capacity){
                requiredDays++;
                curr_load = 0;
            }

            curr_load += w;
        }

        return requiredDays <= days;
    }
}