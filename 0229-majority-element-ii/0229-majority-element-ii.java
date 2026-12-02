class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        int n = nums.length;
        List<Integer> result = new ArrayList<>();
        
        int count1 = 0;
        int count2 = 0;
        int candidate1 = 0;
        int candidate2 = 0;

        for(int i = 0; i < n; i++) {

            if(count1 == 0 && nums[i] != candidate2) {
                candidate1 = nums[i];
                count1 = 1;
            } else if(count2 == 0 && nums[i] != candidate1) {
                candidate2 = nums[i];
                count2 = 1;
            } else if(candidate1 == nums[i]) {
                count1++;
            } else if(candidate2 == nums[i]) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        int threshold = n / 3;

        count1 = 0;
        count2 = 0;
        for(int i = 0; i < n; i++) {
            if(candidate1 == nums[i]) {
                count1++;
            } else if(candidate2 == nums[i]) {
                count2++;
            }
        }

        if(count1 > threshold) {
            result.add(candidate1);
        }

        if(count2 > threshold) {
            result.add(candidate2);
        }

        return result;
    }
}