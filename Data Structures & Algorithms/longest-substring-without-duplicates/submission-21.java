class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Set<Character> set = new HashSet<>();
        int left = 0;
        int count = 0;

        for (int i=0; i<n; i++) {
            char c = s.charAt(i);

            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(c);
            count = Math.max(count, set.size());
        }   

        return count;
    }
}
