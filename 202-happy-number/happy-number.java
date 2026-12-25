class Solution {
    public boolean isHappy(int n) {
        int itr = 0;

        while (itr < 100) {
            int sum = 0;
            itr++;
            int temp = n;
            while (temp != 0) {
                int dig = temp % 10;
                sum += dig * dig;
                temp /= 10;
            }
            n = sum;
            if (sum == 1) {
                return true;
            }
        }

        return false;
    }
}