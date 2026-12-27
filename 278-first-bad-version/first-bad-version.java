/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int beg = 1;
        int end = n;
        int ans = n;
        while(beg <= end){
            int mid = beg + (end - beg) / 2;

            if(isBadVersion(mid)){
                ans = mid;
                end = mid - 1;
            }else{
                beg = mid + 1;
            }
        }

        return ans;
    }
}