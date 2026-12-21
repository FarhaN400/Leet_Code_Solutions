class Solution {
    String s1, s2;
    int n, m;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return solve(0, 0, 0);
    }

    public boolean solve(int i, int j, int diff) {

        // Base case
        if (i == n && j == m) {
            return diff == 0;
        }

        // Memoization
        if (dp[i][j][diff + 1000] != null) {
            return dp[i][j][diff + 1000];
        }

        // Case 1: Digit in s1
        if (diff <= 0 && i < n &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < n &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num)) {
                    return dp[i][j][diff + 1000] = true;
                }
            }
        }

        // Case 2: Digit in s2
        if (diff >= 0 && j < m &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < m &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num)) {
                    return dp[i][j][diff + 1000] = true;
                }
            }
        }

        // Case 3: Both letters must match
        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            return dp[i][j][diff + 1000] =
                solve(i + 1, j + 1, 0);
        }

        // Case 4: Extra characters in s1
        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            return dp[i][j][diff + 1000] =
                solve(i, j + 1, diff - 1);
        }

        // Case 5: Extra characters in s2
        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            return dp[i][j][diff + 1000] =
                solve(i + 1, j, diff + 1);
        }

        return dp[i][j][diff + 1000] = false;
    }
}