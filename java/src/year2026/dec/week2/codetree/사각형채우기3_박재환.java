package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 사각형채우기3_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int MOD = 1_000_000_007;

    static long init(BufferedReader br) throws IOException {
        int n = Integer.parseInt(br.readLine().trim());
        return solution(n);
    }

    static long solution(int n) {
        if (n == 0) return 1;

        long[] dp = new long[n + 1];
        dp[0] = 1;
        dp[1] = 2;

        long sum = 0;
        for (int i = 2; i <= n; i++) {
            if (i >= 3)
                sum = (sum + dp[i - 3]) % MOD;

            dp[i] = (dp[i - 1] * 2 + dp[i - 2] * 3 + sum * 2) % MOD;
        }

        return dp[n];
    }
}