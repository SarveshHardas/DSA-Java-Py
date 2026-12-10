class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int j = 0; j < operations.length; j++) {
            int idx = map.getOrDefault(operations[j][0],0);
            nums[idx] = operations[j][1];
            map.put(nums[idx],idx);
        }

        return nums;
    }
}