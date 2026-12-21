class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder ss = new StringBuilder();
        Arrays.sort(strs);
        int len = Math.min(strs[0].length() , strs[strs.length - 1].length());
        for(int i = 0; i < len; i++){
            String one = strs[0];
            String last = strs[strs.length - 1];
            if(one.charAt(i) == last.charAt(i))
                ss.append(one.charAt(i));
            else{
                return ss.toString();
            }
        }
        return ss.toString();
    }
}