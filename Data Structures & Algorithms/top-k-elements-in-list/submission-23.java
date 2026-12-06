class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket = new List[nums.length + 1];
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i=0; i<bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            bucket[entry.getValue()].add(entry.getKey());
        }

        int ind = 0;
        int[] res = new int[k];

        for (int i=bucket.length-1; i>=0 && ind<k; i--) {
            for (int n : bucket[i]) {
                res[ind++] = n;
                if (ind == k) return res;
            }
        }
        return res;
    }
}
