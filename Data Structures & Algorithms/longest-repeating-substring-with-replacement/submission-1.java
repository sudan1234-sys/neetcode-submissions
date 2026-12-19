class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> window = new HashMap<>();
        int maxFreq = 0;
        char maxKey = 'a';
        int ans = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            if(!window.containsKey(s.charAt(right))) window.put(s.charAt(right),1);
            else window.put(s.charAt(right),window.get(s.charAt(right))+1);
            if(window.get(s.charAt(right))>maxFreq){
                maxFreq=window.get(s.charAt(right));
                maxKey=s.charAt(right);
            }
            while(right-left+1-maxFreq > k){
                window.put(s.charAt(left),window.get(s.charAt(left))-1);
                left++;
            }
            ans = Math.max(ans,right-left+1);
        }
        return ans;
    }
}
