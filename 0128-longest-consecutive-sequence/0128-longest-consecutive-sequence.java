class Solution {
    public int longestConsecutive(int[] nums) {
        
        int n = nums.length;

        if(n == 0) return 0;
        
        HashSet<Integer> set = new HashSet<>();
        int maxLen = 1;

        for(int num : nums) {
            set.add(num);
        }

        for(int num : set) {

            if(set.contains(num - 1)) {
                continue;
            } else if(set.contains(num + 1)) {

                int candidate = num;
                int count = 1;

                while(set.contains(candidate + 1)) {
                    count++;
                    candidate++;
                }

                maxLen = Math.max(maxLen, count);
            }
        }

        return maxLen;
    }
}