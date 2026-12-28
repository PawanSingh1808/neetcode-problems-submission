class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";

        int l = 0, r = 0, stIdx = -1;
        int minLen = Integer.MAX_VALUE, count = 0;

        HashMap<Character, Integer> m = new HashMap<>();
        for (char c : t.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }

        while (r < s.length()) {
            char rightChar = s.charAt(r);
           
            
            if (m.containsKey(rightChar)) {
                if (m.get(rightChar) > 0) {
                    count++;
                }
                m.put(rightChar, m.get(rightChar) - 1);
            }

            while (count == t.length()) {
                if ((r - l + 1) < minLen) {
                    minLen = r - l + 1;
                    stIdx = l;
                }

                char leftChar = s.charAt(l);
                if (m.containsKey(leftChar)) {
                    m.put(leftChar, m.get(leftChar) + 1);
                    if (m.get(leftChar) > 0) {
                        count--;
                    }
                }
                l++;
            }
            r++;
        }
        return stIdx == -1 ? "" : s.substring(stIdx, stIdx + minLen);
    }
}
