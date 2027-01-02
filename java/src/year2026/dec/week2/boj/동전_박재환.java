package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 동전_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static int[] coins;
    static String init(BufferedReader br) throws IOException {
        StringBuilder resultStr = new StringBuilder();
        StringTokenizer st;

        int tc = Integer.parseInt(br.readLine().trim());
        while(tc-- > 0) {
            n = Integer.parseInt(br.readLine().trim());

            coins = new int[n];
            st = new StringTokenizer(br.readLine().trim());
            for(int i = 0; i < n; i++)
                coins[i] = Integer.parseInt(st.nextToken());

            m = Integer.parseInt(br.readLine().trim());

            resultStr.append(solution()).append('\n');
        }

        return resultStr.toString();
    }

    static int solution() {
        int[] dp = new int[m + 1];
        dp[0] = 1;

        for(int coin : coins) {
            for(int i = coin; i <= m; i++)
                dp[i] += dp[i - coin];
        }

        return dp[m];
    }
}
