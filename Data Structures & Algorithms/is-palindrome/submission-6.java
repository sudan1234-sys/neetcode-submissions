class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < s.length() && j >= 0 && i < j) {
            while (i < s.length()
                && !(s.charAt(i) >= 65 && s.charAt(i) <= 90
                    || s.charAt(i) >= 97 && s.charAt(i) <= 122
                    || s.charAt(i) >= 48 && s.charAt(i) <= 57))
                i++;

            while (j >= 0
                && !(s.charAt(j) >= 65 && s.charAt(j) <= 90
                    || s.charAt(j) >= 97 && s.charAt(j) <= 122
                    || s.charAt(j) >= 48 && s.charAt(j) <= 57))
                j--;
                if(i<s.length() && j >=0){
                     char left = s.charAt(i);
            char right = s.charAt(j);

            if (left >= 'A' && left <= 'Z')
                left += 32;
            if (right >= 'A' && right <= 'Z')
                right += 32;

            if (left != right)
                return false;
                }
           
            i++;
            j--;
        }
        return true;
    }
}
