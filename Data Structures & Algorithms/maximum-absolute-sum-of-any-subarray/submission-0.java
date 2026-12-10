class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int sum = 0;
        int max = 0;
        for(int num : nums){
            sum+=num;
            if(sum<0){
                sum = 0;
            }
            if(sum>max){
                max = sum;
            }
        }
        int nsum = 0;
        int max2 = Integer.MIN_VALUE;
        for(int num : nums){
            nsum+=num;
            if(nsum>0){
                nsum = 0;
            }
            if(Math.abs(nsum)>max2){
                max2 = Math.abs(nsum);
            }
        }
        return Math.max(max,max2);
    }
}
