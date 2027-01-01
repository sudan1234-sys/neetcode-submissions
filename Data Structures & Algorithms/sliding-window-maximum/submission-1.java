class Solution {
    static class Pair{
        int index;
        int value;
        Pair(int index, int value){
            this.index = index;
            this.value = value;
        }
    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b.value,a.value));
        int left = 0;
        int [] ans = new int[nums.length-k+1];
        int i = 0;
        for(int right = 0; right < nums.length; right++){
            maxHeap.offer(new Pair(right,nums[right]));
            while(right-left+1>=k){
                while(maxHeap.peek().index < left) maxHeap.poll();
                ans[i++]=maxHeap.peek().value;
                left++;
            }
        }
        return ans;
        
    }
}
