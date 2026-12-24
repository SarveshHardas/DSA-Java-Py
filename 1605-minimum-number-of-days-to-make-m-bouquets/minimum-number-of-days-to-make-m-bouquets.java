class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int flowers = bloomDay.length;
        if (((long) m * k) > flowers) {
            return -1;
        }

        int beg = Integer.MAX_VALUE;
        int end = Integer.MIN_VALUE;
        int ans = 0;

        for (int b : bloomDay) {
            beg = Math.min(b, beg);
            end = Math.max(b, end);
        }

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;

            if (isPossible(bloomDay, mid, m, k)) {
                ans = mid;
                end = mid - 1;
            } else {
                beg = mid + 1;
            }
        }

        return ans;
    }

    private boolean isPossible(int[] bloomDay, int mid, int m, int k) {

        int consecutive = 0;
        int bouquets = 0;

        for (int i = 0; i < bloomDay.length; i++) {

            if (bloomDay[i] <= mid) {
                consecutive++;

                if (consecutive == k) {
                    bouquets++;
                    consecutive = 0;
                }

            } else {
                consecutive = 0;
            }

            if (bouquets >= m) {
                return true;
            }
        }

        return false;
    }

}