class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int res = 0;

        for (int n : nums) set.add(n);

        for (int n : nums) {
            if (set.contains(n-1)) continue;

            int count = 1; // 1, 2
            int current = n; // 2, 3, 4
            while (set.contains(current+1)) {
                count++;
                current++;
            }
            res = Math.max(count, res);
        }
        return res;
    }
}
