class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> hset = new HashSet<>();
        int j = 0;
        for(int i = 0; i < nums.length; i++){
            
            while(i-j>k){
                hset.remove(nums[j]);
                j++;
            }
            if(hset.contains(nums[i])) return true;
            hset.add(nums[i]);
        } 
        return false;
    }
}