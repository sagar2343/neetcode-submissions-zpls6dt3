class Solution {
    public int[] twoSum(int[] nums, int target) {
        if (nums.length == 0) return new int[] {-1, -1};

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int sum = nums[left] + nums[right];

            if (sum == target) return new int[] {left + 1, right + 1};
            if (sum < target) left++; else right--;
        }

        return new int[] {-1, -1};  
    }
}
