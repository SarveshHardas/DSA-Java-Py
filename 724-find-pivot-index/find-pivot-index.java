class Solution {
    public int pivotIndex(int[] nums) {
        if(nums.length <= 1){
            return 0;
        }

        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 0;
        prefix[1] = nums[0];
        suffix[n-1] = 0;
        suffix[n-2] = nums[n-1];
        for(int i = 2; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i-1];
            suffix[n - i - 1] = suffix[n - i] + nums[n - i];
        }

        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(suffix));

        for(int j = 0; j < n; j++){
            if(prefix[j] == suffix[j]){
                return j;
            }
        }

        return -1;
    }
}