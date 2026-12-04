class Solution {
    public int subarraySum(int[] nums, int k) {
        int ans = 0;
        Map<Integer,Integer> freq = new HashMap<>();
        int [] prefix = new int[nums.length];
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum+=nums[i];
            prefix[i]=sum;
            if(sum==k) ans++;
            if(freq.containsKey(sum-k)) ans+=freq.get(sum-k);
            if(!freq.containsKey(sum)) freq.put(sum,1);
            else freq.put(sum,freq.get(sum)+1);
        }
        return ans;
    }
}