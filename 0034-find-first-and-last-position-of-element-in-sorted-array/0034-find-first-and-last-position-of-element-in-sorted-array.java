class Solution {
    public int[] searchRange(int[] nums, int target) {

        int[] res = {-1, -1};

        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);

        res[0] = left;
        res[1] = right;

        return res;
    }

    public int binarySearch(int[] nums, int target, boolean firstPos) {

        int left = 0, right = nums.length - 1;
        int idx = -1;

        while(left <= right) {

            int mid = left + (right - left) / 2;

            if(nums[mid] < target) {
                left = mid + 1;
            } else if(nums[mid] > target) {
                right = mid - 1;
            } else {

                idx = mid;
                if(firstPos) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }

        return idx;
    }
} 