class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;
        int[] res = new int[n];

        int product = 1;
        boolean isZero = false;

        for(int num : nums) {

            if(num == 0 && isZero == false) {
                isZero = true;
            } else {
                product *= num;
            }
        }

        if(isZero && product == 0) {
            return new int[n];
        }

        for(int i = 0; i < n; i++) {

            if(isZero) {
                if(nums[i] == 0) {
                    res[i] = product;
                } else {
                    res[i] = 0;
                }
            } else {
                res[i] = product / nums[i];
            }
        }

        return res;
    }
}