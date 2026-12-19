class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> window = new HashMap<>();
        int left = 0;
        int max = 0;
        for(int right = 0; right < s.length(); right++){
            if(window.containsKey(s.charAt(right)) && window.get(s.charAt(right))>=left){
               left = window.get(s.charAt(right))+1; 
            }
            window.put(s.charAt(right),right);
            max=Math.max(max,right-left+1);
        }
        return max;
        
    }
}
