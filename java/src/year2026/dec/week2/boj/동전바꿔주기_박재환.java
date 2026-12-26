package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 동전바꿔주기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static class Coin {
        int value;
        int count;

        Coin(int value, int count) {
            this.value = value;
            this.count = count;
        }
    }

    static int t, k;
    static Coin[] coins;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        t = Integer.parseInt(br.readLine().trim());
        k = Integer.parseInt(br.readLine().trim());
        coins = new Coin[k];
        for(int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine().trim());
            coins[i] = new Coin(
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken())
            );
        }

        return solution();
    }

    static int solution() {
        int[] dp = new int[t + 1];
        dp[0] =1;

        for(Coin coin : coins) {
            for(int i = t; i >= coin.value; i--) {
                for(int c = 1; c <= coin.count; c++) {
                    int prevValue = i - (coin.value * c);
                    if(prevValue < 0)
                        break;
                    dp[i] += dp[prevValue];
                }
            }
        }

        return dp[t];
    }
}
