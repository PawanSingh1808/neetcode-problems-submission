class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int  n = nums.length;
        int res[] = new int[n-k+1];

        Deque<Integer> deq = new ArrayDeque<>();
        int idx = 0;
        while(idx < k){
            while(!deq.isEmpty() && nums[deq.peekLast()] <= nums[idx]){
                deq.pollLast();
            }
            deq.offerLast(idx);
            idx++;
        }
        res[0] = nums[deq.peekFirst()];

        for(int i=1; i<n-k+1; i++){
            if(!deq.isEmpty() && deq.peekFirst() <= (i-1)){
                deq.pollFirst();
            }

            while(!deq.isEmpty() && nums[deq.peekLast()] <= nums[i+k-1]){
                deq.pollLast();
            }
            deq.offerLast(i+k-1);
                res[i] = nums[deq.peekFirst()];
        }
        return res;
    }
}
