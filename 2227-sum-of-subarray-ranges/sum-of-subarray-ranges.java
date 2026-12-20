class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMin = 0;
        long sumMax = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }
        return sumMax - sumMin;
    }
}