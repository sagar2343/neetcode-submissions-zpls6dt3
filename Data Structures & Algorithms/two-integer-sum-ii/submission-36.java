class Solution {
    public int[] twoSum(int[] num, int target) {
        if (num.length == 0) return new int[] {-1, -1};
        int left = 0;
        int right = num.length - 1;
        while (left <= right) {
            int sum = num[right] + num[left];
            if (sum == target) return new int[] {left+1, right+1};
            if (sum < target) left++; else right--;
        }
        return new int[] {-1, -1};
    }
}
