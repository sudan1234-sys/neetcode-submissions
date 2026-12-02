class Solution {
    public void sortColors(int[] nums) {
        int j = 0;
        for(int i = 0; i < nums.length; i++){
            while(j < nums.length && (nums[j]!=0 || j<=i)) j++;
            if(nums[i]!=0 && j < nums.length){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        j=0;
            for(int i = 0; i < nums.length; i++){
            while(j < nums.length && (nums[j]!=1 || j<=i)) j++;
            if(nums[i]==2 && j < nums.length){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        
    }
}