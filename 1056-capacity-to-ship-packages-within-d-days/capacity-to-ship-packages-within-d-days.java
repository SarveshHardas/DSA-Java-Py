class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int beg = Integer.MIN_VALUE;
        int end = 0;
        int ans = 0;

        for(int w: weights){
            beg = Math.max(beg,w);
            end += w;
        }

        while(beg <= end){
            int mid = beg + (end - beg) / 2;

            if(isPossible(weights,mid,days)){
                ans = mid;
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }

    private boolean isPossible(int[] weights, int mid, int days){
        int requiredDays = 1;
        int curr_load = 0;

        for(int w: weights){
            if(curr_load + w > mid){
                curr_load = 0;
                requiredDays += 1;
            }
            
            curr_load += w;
        }

        return requiredDays <= days;
    }
}