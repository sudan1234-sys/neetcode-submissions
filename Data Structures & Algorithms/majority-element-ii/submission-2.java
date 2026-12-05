class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int a = 0;
        int b = 0;
        int countA = 0;
        int countB = 0;
        int i = 0;
        boolean state = true;
        while(i < nums.length){
          if(countA==0 || nums[i]==a) {
            a = nums[i];
            countA++;
          }
          else if(countB==0 || nums[i]==b){
            b = nums[i];
            countB++;
          }
          else {
            state = false;
            countA--;
            countB--;
          }
          i++;
        }
        countA=0;
        countB=0;
       for(int j = 0; j < nums.length; j++){
          if(nums[j]==a) countA++;
          if(nums[j]==b) countB++;
       }
       List<Integer> ans = new ArrayList<>();
       if(countA>nums.length/3) ans.add(a);
       if(countB>nums.length/3) ans.add(b);
       return ans;
    }
    
}