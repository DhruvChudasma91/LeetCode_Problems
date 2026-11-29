class Solution {
    public int[][] merge(int[][] intervals) {
        
        int n = intervals.length;

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        List<int[]> ans = new ArrayList<>();

        int[] boundry = intervals[0];
        for(int i = 1; i < n; i++) {

            int[] curr = intervals[i];

            if(boundry[1] >= curr[0]) {
                boundry[1] = Math.max(boundry[1], curr[1]);
            } else {

                ans.add(boundry);
                boundry = curr;
            }
        }

        ans.add(boundry);

        return ans.toArray(new int[ans.size()][]);
    }
}