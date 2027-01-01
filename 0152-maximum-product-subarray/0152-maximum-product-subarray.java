class Solution {
    public int maxProduct(int[] nums) {
        
        int n = nums.length;

        int res = Integer.MIN_VALUE;

        int prefix = 1;
        int suffix = 1;

        for(int i = 0; i < n; i++) {

            prefix *= nums[i];

            res = Math.max(res, prefix);

            if(prefix == 0) {
                prefix = 1;
            }
        }

        for(int j = n - 1; j >= 0; j--) {

            suffix *= nums[j];

            res = Math.max(res, suffix);

            if(suffix == 0) {
                suffix = 1;
            }
        }

        return res;
    }
}