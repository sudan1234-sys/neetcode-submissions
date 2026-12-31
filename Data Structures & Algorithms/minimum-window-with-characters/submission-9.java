class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()) return "";
        Map<Character,Integer> hmap = new HashMap<>();
        for(char c : t.toCharArray()){
            if(!hmap.containsKey(c)) hmap.put(c,1);
            else hmap.put(c,hmap.get(c)+1);
        }
        int ans = Integer.MAX_VALUE;
        StringBuilder sb = new StringBuilder("");
        Map<Character,Integer> temp = new HashMap<>(hmap);
        int left = 0;
        int start = 0;
        int missing = t.length();
        for(int right = 0; right  < s.length(); right++){
            if(hmap.containsKey(s.charAt(right))){
                if(hmap.get(s.charAt(right))>0) missing--;
                hmap.put(s.charAt(right),hmap.get(s.charAt(right))-1);
            }
            while(missing==0){
                if(right-left+1<ans){
                    ans = right-left+1;
                    start = left;
                }
               if(hmap.containsKey(s.charAt(left))){
                hmap.put(s.charAt(left),hmap.get(s.charAt(left))+1);
                if(hmap.get(s.charAt(left))>0) missing++;
               }
                left++;
            }
        }
        return ans == Integer.MAX_VALUE ? "" : s.substring(start, start + ans);

    }
}
