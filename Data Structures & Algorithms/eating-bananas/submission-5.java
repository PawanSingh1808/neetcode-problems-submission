class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int st = 1;
        Arrays.sort(piles);
        int end = piles[piles.length-1];
        while(st <= end){
            int k = st+ (end-st)/2;
            int time = 0;
            for(int i=0; i<piles.length; i++)
            time += Math.ceil((double)piles[i]/k);
            
            if(time <= h){
                end = k-1;
            }else{
                st = k+1;
            }
        }
        return st;
    }
}
