class Solution {
    public void rotate(int[] nums, int k) {
        if(k % nums.length == 0) return;
        int rotate = k % nums.length;
        int i = 0;
        while(i < rotate){
            int temp = nums[nums.length-1];
            for(int j = nums.length-1; j > 0; j--){
                nums[j]=nums[j-1];
            }
            nums[0] = temp;
            i++;
        }
    }
}