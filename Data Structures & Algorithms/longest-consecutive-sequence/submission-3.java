class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        Set<Integer> hset = new HashSet<>();
        for (int num : nums) {
            hset.add(num);
        }

        for (int num : nums) {
            if (!hset.contains(num - 1)) {
                int count = 1;
                while (hset.contains(num + 1)) {
                    count++;
                    num++;
                    hset.remove(num);
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
}
