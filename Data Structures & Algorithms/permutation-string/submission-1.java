class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int [] s1freq = new int[26];
        for(char c : s1.toCharArray()){
            s1freq[c-97]++;
        }
        int k = s1.length();
        int left = 0;
        int [] s2freq = new int [26];
        boolean state = true;
        for(int right = 0; right < s2.length(); right++){
            s2freq[s2.charAt(right)-97]++;
            while(right-left+1>=k){
                for(int i = 0; i < 26; i++){
                    if(s1freq[i]!=s2freq[i]) {
                        state = false;
                        break;
                    }
                }
                if(state) return true;
                s2freq[s2.charAt(left)-97]--;
                left++;
                state=true;
            }
            
        }
        return false;
        
    }
}
