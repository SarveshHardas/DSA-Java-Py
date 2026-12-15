class Solution {
    public int pivotIndex(int[] nums) {
        int tot = 0;
        int n = nums.length;
        for(int num: nums){
            tot += num;
        }

        int leftSum = 0;
        for(int i = 0; i < n; i++){
            int rightSum = tot - leftSum - nums[i];

            if(leftSum == rightSum){
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }
}