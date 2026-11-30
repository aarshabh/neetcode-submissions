class Solution {
    public int lengthOfLongestSubstring(String s) {
        StringBuilder str = new StringBuilder();
        String res = "";
        for (char c : s.toCharArray()) {
            int index = str.indexOf(String.valueOf(c));
            if (index != -1) {
                str.delete(0, index + 1);
            } 
            str.append(c);
            if (str.length() > res.length())
                res = str.toString();
        }
        return res.length();
    }
}
