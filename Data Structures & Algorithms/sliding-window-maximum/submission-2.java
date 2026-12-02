class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> que = new ArrayDeque<>();
        int n = nums.length;
        int[] res = new int[n-k+1];

        for (int i = 0; i < n; i++) {
            while (!que.isEmpty() && que.peekFirst() <= i-k)
                que.pollFirst();

            while (!que.isEmpty() && nums[que.peekLast()] <= nums[i])
                que.pollLast();

            que.offerLast(i);
            if (i >= k-1)
                res[i-k+1] = nums[que.peekFirst()];
        }
        return res;
    }
}
