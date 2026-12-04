class Solution {
    public int[] frequencySort(int[] nums) {
        Arrays.sort(nums);
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> {
            int cmp = a[1] - b[1];
            if(cmp == 0) {
                return b[0] - a[0];
            }
            return cmp;
        });

        for(int i = 0;i < nums.length;i++) {
            int count = 0;
            while((i + 1) < nums.length && nums[i] == nums[i + 1]) {
                i++;
                count++;
            }
            q.offer(new int[]{nums[i], count + 1});
        }

        int[] res = new int[nums.length];

        int j = 0;

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int num = curr[0];
            int count = curr[1];

            int i = 0;
            while(i < count) {
                res[j] = num;
                j++;
                i++;
            }
        }
        return res;
    }
}