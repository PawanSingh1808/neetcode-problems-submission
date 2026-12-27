class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int ans = 0;
        int l = 0;
        int maxf = 0;

        for (int r = 0; r < s.length(); r++) {
            hm.put(s.charAt(r), hm.getOrDefault(s.charAt(r), 0) + 1);
            maxf = Math.max(maxf, hm.get(s.charAt(r)));

            while ((r - l + 1) - maxf > k) {
                // Fixed: subtract 1 from the retrieved count, not the char
                hm.put(s.charAt(l), hm.get(s.charAt(l)) - 1);
                l++;
            }

            ans = Math.max(ans, (r - l + 1));
        }

        return ans;
    }
}
