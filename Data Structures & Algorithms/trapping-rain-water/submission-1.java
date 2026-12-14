class Solution {
    public int trap(int[] height) {
        int i = 0;
        int j = height.length-1;
        int leftMax = 0;
        int rightMax = 0;
        int ans = 0;
        while(i<j){
        leftMax=Math.max(leftMax,height[i]);
        rightMax=Math.max(rightMax,height[j]);    
        if(height[i]<=height[j]){
            ans+=Math.min(leftMax,rightMax)-height[i];
            i++;
        }
        else {
            ans+=Math.min(leftMax,rightMax)-height[j];
            j--;
        }
        }
        return ans;
    }
}
