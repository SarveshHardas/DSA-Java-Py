class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        int start = 0;

        for (int i = 0; i < nums.length; i++) {

            if (i == nums.length - 1 ||
                (long) nums[i + 1] != (long) nums[i] + 1) {

                if (start == i) {
                    ans.add("" + nums[i]);
                } else {
                    ans.add(nums[start] + "->" + nums[i]);
                }

                start = i + 1;
            }
        }

        return ans;
    }
}