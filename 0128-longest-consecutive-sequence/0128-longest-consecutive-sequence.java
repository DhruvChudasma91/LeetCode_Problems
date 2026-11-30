class Solution {
    public int longestConsecutive(int[] nums) {
        
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for(int num : set) {

            if(set.contains(num - 1)) {
                continue;
            } else {

                int currLen = 1;
                int currNum = num;

                while(set.contains(currNum + 1)) {
                    currLen++;
                    currNum++;
                }

                longest = Math.max(longest, currLen);
            }
        }

        return longest;
    }
}