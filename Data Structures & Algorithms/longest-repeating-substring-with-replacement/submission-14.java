class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();   
        int left = 0;
        int win = 0;
        int[] count = new int[26];
        int maxFreq = 0;
        int maxWin = 0;

        for (int i=0; i<n; i++) {
            count[s.charAt(i) - 'A']++;

            maxFreq = Math.max(maxFreq, count[s.charAt(i) - 'A']);
            win = i - left + 1;

            if (win - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            win = i - left + 1;
            maxWin = Math.max(maxWin, win);
        }

        return maxWin;
    }
}
