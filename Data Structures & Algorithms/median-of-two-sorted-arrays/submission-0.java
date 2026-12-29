class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int res[] = new int[m+n];
        int idx = 0;
        int st = 0, end = res.length-1;

        for(int i=0; i<m; i++){
            res[idx++] = nums1[i];
        }

        for(int i=0; i<n; i++){
            res[idx++] = nums2[i];
        }

        Arrays.sort(res);

        int mid = st + (end-st)/2;
        if(res.length % 2 != 0){
            return res[mid];
        }else{
            return (res[mid]+res[mid+1])/2.0;
        }
    }
}
