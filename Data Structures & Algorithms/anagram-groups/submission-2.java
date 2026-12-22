class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] t = s.toCharArray();
            Arrays.sort(t);
            String temp = new String(t);
            if(map.containsKey(temp)){
                
                map.get(temp).add(s);
            }
            else{
                map.put(temp,new ArrayList<>(List.of(s)));
            }
        }
    // System.out.println()
        List<List<String>> l  = new ArrayList<>();
        for(List<String> t: map.values()){
        // System.out.print(t);
            l.add(t);
        }
        return l;
     }
}
