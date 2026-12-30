class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();

        for(int i : nums){
            m.put(i, m.getOrDefault(i, 0)+1);
        }

        List<int []> l = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry : m.entrySet()){
            l.add(new int[] {entry.getValue(), entry.getKey()});
        }

        l.sort((a, b) -> b[0]-a[0]);

        int[] ans = new int[k];

        for(int i=0; i<k; i++){
            ans[i] = l.get(i)[1];
        }

        return ans;
    }
}
