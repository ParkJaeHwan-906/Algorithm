package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 피보나치수_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int init(BufferedReader br) throws IOException {
        int n = Integer.parseInt(br.readLine().trim());
        return solution(n);
    }

    static int solution(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;
        for(int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}
