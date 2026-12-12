class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long sec = 0;

        for(int n: nums){
            n = Math.abs(n);
            if(n > first){
                sec = first;
                first = n;
            }else if(n > sec){
                sec = n;
            }
        }

        return first * sec * 100000;
    }
}