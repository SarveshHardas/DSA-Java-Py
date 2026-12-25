class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int beg = Integer.MIN_VALUE;
        int end = 0;
        int ans = 0;

        for (int w : weights) {
            beg = Math.max(w, beg);
            end += w;
        }

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;

            int requiredDay = 1;
            int curr_load = 0;

            for(int w: weights){
                if(curr_load + w > mid){
                    requiredDay++;
                    curr_load = 0;
                }

                curr_load += w;
            }

            if(requiredDay <= days){
                ans = mid;
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }
}