class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int sum = 0;
        int best = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            sum += gain[i];
            best = Math.max(sum,best);
        }

        if(best < 0){
            return 0;
        }

        return best;
    }
}