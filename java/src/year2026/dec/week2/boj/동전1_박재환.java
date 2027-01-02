package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 동전1_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, k;
    static int[] coins;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        coins = new int[n];
        for(int i = 0; i < n; i++)
            coins[i] = Integer.parseInt(br.readLine().trim());

        return solution();
    }

    static int solution() {
        int[] dp = new int[k + 1];
        dp[0] = 1;
        for(int coin : coins) {
            for(int i = coin; i <= k; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[k];
    }
}
