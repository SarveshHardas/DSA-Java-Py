class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int j = s.length()-1;

        while(i <= j){
            char startChar = s.charAt(i);
            char endChar = s.charAt(j);

            if(startChar == endChar){
                return i;
            }
            i++;
            j--;
        }

        return -1;
    }
}