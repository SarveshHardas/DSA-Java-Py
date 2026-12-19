class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder word = new StringBuilder();

        for(String w: words){
            word.append(w);
            if(s.equals(word.toString())){
                return true;
            }
        }

        return false;
    }
}