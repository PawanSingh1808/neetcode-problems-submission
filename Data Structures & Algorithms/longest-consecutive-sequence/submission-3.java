class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n == 0){
            return 0;
        }
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int maxLen = 0;
        for(Integer elem : set){
            int prevElem = elem-1;
            if(!set.contains(prevElem)){
                int len = 1;
                int nextElem = elem + 1;
                while(set.contains(nextElem)){
                    len++;
                    nextElem++;
                }
                maxLen = Math.max(maxLen,len);
            }
        }
        return maxLen;
    }
}
