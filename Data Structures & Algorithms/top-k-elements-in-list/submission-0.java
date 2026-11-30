class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    int [] ans = new int[k];
    PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));
        Map<Integer,Integer> freq = new HashMap<>();
        for(int num : nums){
            if(!freq.containsKey(num)) freq.put(num,1);
            else freq.put(num,freq.get(num)+1);
        }

        for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
            maxHeap.offer(entry);
        }
        int i = 0;
        while(!maxHeap.isEmpty() && i < k){
              ans[i]=maxHeap.poll().getKey();
              i++;
        }
        return ans;
    }
}
