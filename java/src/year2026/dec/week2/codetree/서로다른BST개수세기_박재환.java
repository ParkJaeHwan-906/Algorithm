package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 서로다른BST개수세기_박재환 {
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
        dp[0] = 1;
        for(int i = 1; i <= n; i++) {
            for(int root = 1; root <= i; root++) {
                int l = root - 1;
                int r = i - root;
                dp[i] += dp[l] * dp[r];
            }
        }
        return dp[n];
    }
}
