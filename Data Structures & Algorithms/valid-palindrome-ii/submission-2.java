class Solution {
    public boolean validPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        boolean state = true;
        boolean ans = true;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j) && !state){ 
                ans = false;
                break;
            }
            if(s.charAt(i)!=s.charAt(j) && state) {
                if(i < j && s.charAt(i+1)==s.charAt(j)) i++;
                else if(i < j && s.charAt(i)==s.charAt(j-1)) j--;
                else {
                    ans = false;
                    break;
                    }
                state = false;
            }
            i++;
            j--;
        }
        i = 0;
        j = s.length()-1;
        state = true;
        boolean ans2 = true;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j) && !state){ 
                ans2 = false;
                break;
            }
            if(s.charAt(i)!=s.charAt(j) && state) {
                if(i < j && s.charAt(i)==s.charAt(j-1)) j--;
                else if(i < j && s.charAt(i+1)==s.charAt(j)) i++;
                else {
                    ans2 = false;
                    break;
                    }
                state = false;
            }
            i++;
            j--;
        }
        return ans||ans2;
        
    }
}