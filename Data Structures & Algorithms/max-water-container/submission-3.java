class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length-1;
        int max = 0;
        while(i<j){
            int area = Math.min(heights[j],heights[i])*(j-i);
            max = Math.max(area,max);
            if(heights[i]<heights[j]){
                int last = heights[i++];
                while(i<j && heights[i]<=last) i++;
            }
            else if(heights[j]<heights[i]) {
                int last = heights[j--];
                while(i<j && heights[j]<=last) j--;
            }
            else i++; 
        }
        return max;
    }
}
