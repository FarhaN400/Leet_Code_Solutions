
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] d = new int[n];

        // Step 1: Calculate differences
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 2: Build left DP
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 && d[i] == d[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 3: Build right DP
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n && d[i + 1] == d[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: Try changing each element
        int ans = 3;

        for (int i = 0; i < n; i++) {

            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Extend from left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend from right
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Connect left and right
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    diff /= 2;

                    int len = 3;

                    if (i > 1 && diff == d[i - 1]) {
                        len += left[i - 1] - 1;
                    }

                    if (i < n - 2 && diff == d[i + 2]) {
                        len += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
