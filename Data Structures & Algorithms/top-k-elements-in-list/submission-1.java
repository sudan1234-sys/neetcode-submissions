class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    int [] ans = new int[k];
    PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(a.getValue(),b.getValue()));
        Map<Integer,Integer> freq = new HashMap<>();
        for(int num : nums){
            if(!freq.containsKey(num)) freq.put(num,1);
            else freq.put(num,freq.get(num)+1);
        }

        for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
            maxHeap.offer(entry);
            while(!maxHeap.isEmpty() && maxHeap.size()>k){
                  maxHeap.poll();
            }
            
        }
        int i = 0;
        for(Map.Entry<Integer,Integer> entry : maxHeap){
            ans[i++]=entry.getKey();
        }
        return ans;
    }
}
