class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(!stack.isEmpty()){
                char last = stack.peek();

                int diff = Math.abs(ch-last);

                if(diff == 1 || diff == 25){
                    stack.pop();
                }else{
                    stack.push(ch);
                }
            }else{
                stack.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while(!stack.isEmpty()){
            ans.append(stack.pop());
        }

        return ans.reverse().toString();
    }
}