class Solution {
    public boolean isPerfectSquare(int num) {
        if(num == 1 || num == 0){
            return true;
        }

        int beg = 1;
        int end = num / 2;

        while(beg <= end){
            int mid = beg + (end - beg) / 2;

            if((long) mid * mid == num){
                return true;
            }else if((long) mid * mid < num){
                beg = mid + 1;
            }else{
                end = mid - 1;
            }
        }

        return false;
    }
}