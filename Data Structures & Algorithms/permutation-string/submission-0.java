class Solution {

    public boolean isFreq(int freq[], int winFreq[]){
        for(int i=0; i<26; i++){
            if(freq[i] != winFreq[i]) return false;
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int freq[] = new int[26];
        for(int i=0; i<n; i++){
            freq[s1.charAt(i)-'a']++;
        }

        int winSize = n;

        for(int i=0; i<m; i++){
            int winIdx = 0;
            int idx = i;
            int winFreq[] = new int[26];

            while(winIdx < winSize && idx < m){
                winFreq[s2.charAt(idx) - 'a']++;
                winIdx++;
                idx++;
            }

            if(isFreq(freq,winFreq)){
                return true;
            }
        }
        return false;
    }
}
