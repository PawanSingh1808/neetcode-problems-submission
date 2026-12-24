class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm = new HashMap<>();
        for(String s : strs){
            char charArray[] = s.toCharArray();
            Arrays.sort(charArray);
            String sortS = new String(charArray);
            hm.putIfAbsent(sortS , new ArrayList<>());
            hm.get(sortS).add(s);
        }
        return new ArrayList<>(hm.values());
    }
}
