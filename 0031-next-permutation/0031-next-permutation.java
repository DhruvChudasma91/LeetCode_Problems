class Solution {

    public void reverse(int from, int[] nums) {

        int start = from;
        int end = nums.length - 1;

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

        int ind1 = -1;

        for(int i = n - 2; i >= 0; i--) {

            if(nums[i] < nums[i+1]) {
                ind1 = i;
                break;
            }
        }

        if(ind1 == -1) {
            reverse(0, nums);
            return;
        }

        int ind2 = -1;

        for(int i = n-1; i >= 0; i--) {

            if(nums[i] > nums[ind1]) {
                ind2 = i;
                break;
            }
        }

        //Swap the elements
        int temp = nums[ind1];
        nums[ind1] = nums[ind2];
        nums[ind2] = temp;

        reverse(ind1 + 1, nums);
    }
}