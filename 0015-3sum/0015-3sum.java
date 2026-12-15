class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < n - 2; i++) {

            if(i > 0 && nums[i-1] == nums[i]) {
                continue;
            }

            int j = n - 1;
            int k = i + 1;

            while(k < j) {

                int sum = nums[i] + nums[j] + nums[k];

                if(sum < 0) {
                    k++;

                    while(k < j && nums[k-1] == nums[k]) {
                        k++;
                    } 

                } else if(sum > 0) {
                    j--;

                    while(j > k && nums[j+1] == nums[j]) {
                        j--;
                    }

                } else {

                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    k++;
                    j--;
                    
                    while(k < j && nums[k-1] == nums[k]) {
                        k++;
                    }

                    while(j > k && nums[j+1] == nums[j]) {
                        j--;
                    }

                }
            }
        }

        return res;

    }
}