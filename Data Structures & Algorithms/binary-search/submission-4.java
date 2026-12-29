class Solution {
    public int binarySearch(int[] nums,int target, int st, int end){
        while(st <= end){
            int mid = st+(end-st)/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[mid] > target){
                return binarySearch(nums,target,st,mid-1);
            }else{
                return binarySearch(nums,target,mid+1,end);
            }
        }
            return -1;
    }
    public int search(int[] nums, int target) {
       return binarySearch(nums,target,0,nums.length-1);
    }
}
