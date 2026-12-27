class Solution {
    public int characterReplacement(String s, int k) {
        int ans = 0;

        HashSet<Character> ch = new HashSet<>();
        for(char c : s.toCharArray()){
            ch.add(c);
        }
        for(char c : ch){
            int len = 0, l = 0;
            for(int r = 0; r < s.length(); r++){
                if(s.charAt(r) == c){
                    len++;
                }

                if((r-l+1)-len > k){
                    if(s.charAt(l) == c ){
                        len--;
                    }
                     l++;
                }
               ans = Math.max(ans,(r-l+1));
            }
        }
        return ans;
    }
}
