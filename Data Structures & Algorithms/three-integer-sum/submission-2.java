class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for(int  i = 0; i < nums.length-2; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j = i+1; j < nums.length-1; j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                for(int k = j+1; k < nums.length; k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        List list = new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[k]);
                        ans.add(list);
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
