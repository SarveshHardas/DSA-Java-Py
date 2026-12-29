class Solution {
    public List<String> summaryRanges(int[] nums) {
        ArrayList<String> ans = new ArrayList<>();
        if(nums.length == 1){
            ans.add(""+nums[0]);
            return ans;
        }
        List<List<Integer>> intervals = new ArrayList<>();
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] - nums[j - 1] != 1) {
                List<Integer> intrvl = new ArrayList<>();
                intrvl.add(nums[i]);
                intrvl.add(nums[j-1]);
                intervals.add(intrvl);
                i = j;
            }
            
            if(j == nums.length - 1 && nums[j]-nums[j-1] != 1){
              List<Integer> intrvl = new ArrayList<>();
                intrvl.add(nums[j]);
                intrvl.add(nums[j]);
                intervals.add(intrvl);
            }
            if(j == nums.length - 1 && nums[j]-nums[j-1] == 1){
                List<Integer> intrvl = new ArrayList<>();
                intrvl.add(nums[i]);
                intrvl.add(nums[j]);
                intervals.add(intrvl);
            }
        }

        for(int k = 0; k < intervals.size(); k++){
            if((long) intervals.get(k).get(0) != (long) intervals.get(k).get(1)){
                ans.add(intervals.get(k).get(0) + "->" + intervals.get(k).get(1));
            }else{
                ans.add(""+intervals.get(k).get(0));
            }
        }

        System.out.println(ans);
        return ans;
    }
}