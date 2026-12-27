class Solution {
    public int mySqrt(int x) {
        if (x == 0 || x == 1)
            return x;

        int beg = 0;
        int end = x / 2;
        int ans = 0;

        while (beg <= end) {
            int mid = beg + (end - beg) / 2;

            if ((long) mid * mid <= x) {
                ans = mid;
                if ( (long) mid * mid == x) {
                    break;
                }
                beg = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans;
    }
}