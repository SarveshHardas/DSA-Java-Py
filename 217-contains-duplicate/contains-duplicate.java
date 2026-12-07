class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<>();

        for(int n: nums){
            if(!s.contains(n)){
                s.add(n);
            }else{
                return true;
            }
        }

        return false;
    }
}