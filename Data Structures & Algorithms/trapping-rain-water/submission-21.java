class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1;
        int maxl = 0;
        int maxr = 0;
        int water = 0;

        while (left < right) {
            maxl = Math.max(maxl, height[left]);
            maxr = Math.max(maxr, height[right]);

            if (maxl < maxr) {
                water += maxl - height[left];
                left++;
            } else {
                water += maxr - height[right];
                right--;
            }
        }
        return water;
    }
}
