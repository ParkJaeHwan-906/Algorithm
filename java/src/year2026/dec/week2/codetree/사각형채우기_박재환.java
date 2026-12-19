package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 사각형채우기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int MOD = 10_007;

    static int init(BufferedReader br) throws IOException {
        int n = Integer.parseInt(br.readLine().trim());
        return solution(n);
    }

    static int solution(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i = 2; i <= n; i++) {
            dp[i] = (dp[i - 1] + dp[i - 2]) % MOD;
        }
        return dp[n];
    }
}
