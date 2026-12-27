class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];

        Deque<Integer> sc = new ArrayDeque<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int n: nums2){
            while(!sc.isEmpty() && sc.peek() < n){
                map.put(sc.pop(),n);
            }

            sc.push(n);
        }

        int i = 0;
        
        for(int n: nums1){
            int nge = map.getOrDefault(n,-1);
            ans[i++] = nge;
        }

        return ans;
    }
}