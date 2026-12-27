class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int beg = 1;
        int end = Integer.MIN_VALUE;
        
        for(int n: nums){
            end = Math.max(n,end);
        }

        int ans = end;

        while(beg <= end){
            int mid = beg + (end - beg) / 2;

            if(isPossible(nums, threshold, mid)){
                ans = Math.min(mid,ans);
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }

    private boolean isPossible(int[] nums, int threshold, int mid){
        int total = 0;

        for(int n: nums){
            total += (n + (mid - 1)) / mid;
        }

        return total <= threshold;
    }
}