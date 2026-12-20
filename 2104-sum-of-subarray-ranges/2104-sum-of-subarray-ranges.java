class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;

        int[] stack = new int[n + 1];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] < nums[i])) {
                int j = stack[top--];

                int left = j - (top >= 0 ? stack[top] : -1);
                int right = i - j;

                ans += (long) nums[j] * left * right;
            }

            stack[++top] = i;
        }

        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] > nums[i])) {
                int j = stack[top--];

                int left = j - (top >= 0 ? stack[top] : -1);
                int right = i - j;

                ans -= (long) nums[j] * left * right;
            }

            stack[++top] = i;
        }

        return ans;
    }
}