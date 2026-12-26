class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i=0; i<numbers.length; i++){
            int first = numbers[i];
            int second = target - first;
            if(m.containsKey(second)){
                return new int[]{m.get(second),i+1};
            }
            m.put(numbers[i],i+1);
      }
      return new int[0];
    }
}
