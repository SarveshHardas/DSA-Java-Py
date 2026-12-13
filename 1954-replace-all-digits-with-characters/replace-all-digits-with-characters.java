class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        System.out.println(arr);
        for (int i = 1; i < arr.length; i += 2) {
            char ch = (char) (s.charAt(i-1) + (s.charAt(i) - '0'));
            System.out.println(ch);
            arr[i] = ch;
        }

        return new String(arr);
    }
}