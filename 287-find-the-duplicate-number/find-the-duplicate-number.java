class Solution {
    public int findDuplicate(int[] nums) {
        boolean[] set = new boolean[nums.length + 1];

        for (int n : nums) {
            if (set[n]) {
                return n;
            }

            set[n] = true;
        }

        return -1;
    }
}