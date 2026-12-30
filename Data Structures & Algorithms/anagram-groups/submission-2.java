class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();

        for(String str : strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String s = new String(chars);

            m.computeIfAbsent(s, k -> new ArrayList<>()).add(str);
        }

        List<List<String>> ans = new ArrayList<>();
        
        for(Map.Entry<String, List<String>> entry : m.entrySet()){
            ans.add(entry.getValue());
        }

        return ans;
    }
}
