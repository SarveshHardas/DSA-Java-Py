class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max_pile = Integer.MIN_VALUE;
        int total = 0;
        for (int p : piles) {
            if (p > max_pile) {
                max_pile = p;
            }
            total += p;
        }

        int beg = 1;
        int end = max_pile;
        int min_speed = max_pile;

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;
            long hrs = 0;

            for (int p : piles) {
                hrs += (long) (p + mid - 1) / mid;
            }

            if (hrs <= h) {
                min_speed =(int) mid;
                end = mid - 1;
            } else {
                beg = mid + 1;
            }
        }

        return min_speed;
    }
}