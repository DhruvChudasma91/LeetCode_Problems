class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int i = m - 1;
        int j = n - 1;

        for(int p = m + n - 1; p >= 0; p--) {

            if(j < 0) {
                break;
            }

            if(i < 0 || nums2[j] >= nums1[i]) {
                nums1[p] = nums2[j];
                j--;
            } else {
                nums1[p] = nums1[i];
                i--;
            }
        }
    }
}