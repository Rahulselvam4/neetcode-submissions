class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] t = s.toCharArray();
            Arrays.sort(t);
            String temp = new String(t);
            map.putIfAbsent(temp,new ArrayList<>());
            map.get(temp).add(s); 
        }
        return new ArrayList<>(map.values());
     }
}
