class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder word = new StringBuilder();

        for(String w: words){
            word.append(w);
            System.out.println(s);
            System.out.println(word);
            if(s.equals(word.toString())){
                return true;
            }
        }

        return false;
    }
}