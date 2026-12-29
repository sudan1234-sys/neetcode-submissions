class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new LinkedList<>();
        int [] nums = new int[arr.length+1];
        int i = 0;
        for(i = 0; i < arr.length; i++){
            if(arr[i]<x) nums[i]=arr[i];
            else {
                nums[i]=x;
                break;
            }
        }
        if(i==arr.length) nums[i]=x;
        else {
            int j = i+1;
            while(i<arr.length){
                nums[j]=arr[i];
                j++;
                i++;
            }
        }
        if(nums[0]==x){
            for(int p = 1; p<=k; p++){
                ans.add(nums[p]);
            }
            return ans;
        }
        if(nums[nums.length-1]==x){
            for(int p = nums.length-2; p>nums.length-2-k; p--){
                ans.addFirst(nums[p]);
            }
            return ans;
        }
        int s = 0;
        int e = 0;
        for(int p = 0; p < nums.length; p++){
            if(nums[p]==x && p > 0 && p < nums.length-1){
                s=p-1;
                e=p+1;
            }
        }
        while(k!=0 && s>=0 && e<nums.length){
            if(Math.abs(nums[s]-x)<=Math.abs(nums[e]-x)) {
                ans.addFirst(nums[s]);
                s--;
            }
            else {
                ans.add(nums[e]);
                e++;
            }
            k--;
        }
        while(k!=0 && s>=0){
            ans.addFirst(nums[s]);
            s--;
            k--;
        }
        while(k!=0 && e<nums.length){
            ans.add(nums[e]);
            e++;
            k--;
        }
        return ans;
    }
}