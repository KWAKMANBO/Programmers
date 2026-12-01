import java.util.*;

class Solution {
    // m은 열, n은 행
    public int solution(int m, int n, int[][] puddles) {
        int MAX_VALUE = 1000000007;

        int[][] dp = new int[n + 1][m + 1];
        dp[1][1] = 1;
        // 좌표는 (m,n)으로 열 행 순서를 가짐
        for (int[] p : puddles) {
            dp[p[1]][p[0]] = -1;
        }

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (dp[i][j] == -1)continue;

                if (dp[i - 1][j] != -1) dp[i][j] += dp[i - 1][j];

                if (dp[i][j - 1] != -1) dp[i][j] += dp[i][j - 1];
                
                dp[i][j] %= MAX_VALUE;
            }
        }

        return dp[n][m];
    }
}