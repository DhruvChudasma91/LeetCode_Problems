class Solution {

    public void reverse(int idx, int[] nums) {

        int start = idx, end = nums.length - 1;

        while(start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public void nextPermutation(int[] nums) {
        
        int n = nums.length;

        int idx1 = -1, idx2 = -1;

        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] < nums[i+1]) {
                idx1 = i;
                break;
            }
        }

        if(idx1 == -1) {
            reverse(0, nums);
            return;
        }

        for(int i = n-1; i > idx1; i--) {

            if(nums[i] > nums[idx1]) {
                int temp = nums[i];
                nums[i] = nums[idx1];
                nums[idx1] = temp;
                break;
            }
        }

        reverse(idx1 + 1, nums);

    }
}