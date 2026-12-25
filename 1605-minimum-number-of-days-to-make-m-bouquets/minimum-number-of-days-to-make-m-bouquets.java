class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int flowers = bloomDay.length;

        if ((long) m * k > flowers) {
            return -1;
        }

        int ans = 0;
        int beg = Integer.MAX_VALUE;
        int end = Integer.MIN_VALUE;

        for (int b : bloomDay) {
            beg = Math.min(beg, b);
            end = Math.max(end, b);
        }

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;

            int consecutive = 0;
            int bouquets = 0;
            int req_b = m;

            for (int i = 0; i < flowers; i++) {
                if (bloomDay[i] <= mid) {
                    consecutive++;
                    if (consecutive == k) {
                        consecutive = 0;
                        bouquets++;
                    }
                } else {
                    consecutive = 0;
                }

            }
            if (bouquets - req_b >= 0) {
                ans = mid;
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }
}