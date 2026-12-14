class Solution {
    public int trap(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int [] suffix = new int[ height.length];
        int [] prefix = new int[ height.length];
        for(int i = height.length-1; i >=0; i--){
            if(stack.isEmpty()){
                suffix[i]=-1;
                stack.push(height[i]);
            }
            else {
                if(height[i]<=stack.peek()){
                    suffix[i] = stack.peek();
                }
                else {
                    suffix[i] = -1;
                    stack.push(height[i]);
                }
            }
        }
        stack.clear();
      for(int i = 0; i < height.length; i++){
        if(stack.isEmpty()) {
            prefix[i]=-1;
            stack.push(height[i]);
        }
        else {
            if(height[i]<stack.peek()){
                prefix[i]=stack.peek();
            }
            else {
                prefix[i]=-1;
                stack.push(height[i]);
            }
        }
      }
      int ans = 0;
      for(int i = 0; i < height.length; i++){
        if(suffix[i] > -1 && prefix[i] > -1){
            ans+=Math.min(suffix[i],prefix[i])-height[i];
        }
      }
      return ans;
    }
}
