class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // Minimum is strictly in the right half (rotation inflection is past mid)
                left = mid + 1;
            } else if (nums[mid] < nums[right]) {
                // Minimum is in the left half, including mid
                right = mid;
            } else {
                // nums[mid] == nums[right]: duplicates hide which half has the minimum,
                // so safely shrink the right boundary by 1
                right--;
            }
        }

        return nums[left];
    }
}