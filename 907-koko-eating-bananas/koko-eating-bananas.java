class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int beg = 1;
        int end = Integer.MIN_VALUE;
        for (int p : piles) {
            end = Math.max(end, p);
        }

        int ans = end;

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;
            long hrs = 0;

            for(int p: piles){
                hrs += (long) (p + (mid - 1)) / mid;
            }

            if(hrs <= h){
                ans = mid;
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }
}