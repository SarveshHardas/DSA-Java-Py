class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();

        for(String str: strs){
            char[] strs_arr = str.toCharArray();
            Arrays.sort(strs_arr);
            String s = new String(strs_arr);
            if(!map.containsKey(s)){
                map.put(s, new ArrayList<>());
            }
            
            map.get(s).add(str);
        }

        return new ArrayList<>(map.values());
    }
}