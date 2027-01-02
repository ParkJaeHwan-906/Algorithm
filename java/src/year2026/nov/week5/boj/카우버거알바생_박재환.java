package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 카우버거알바생_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static class Order {
        int burger;
        int fries;
        Order(int burger, int fries) {
            this.burger = burger;
            this.fries = fries;
        }
    }

    static int n, m, k;
    static Order[] orders;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());           // 주문 수
        m = Integer.parseInt(st.nextToken());           // 치즈 버거 수
        k = Integer.parseInt(st.nextToken());           // 감자튀김 수

        orders = new Order[n];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            orders[i] = new Order(
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()));
        }

        return solution();
    }

    static int[][][] dp;
    static int solution() {
        dp = new int[n][m + 1][k + 1];                  // [cur][burger][fries]
                                                        // : cur 주문부터 추가로 받을 수 있는 최대 주문 수
        for(int i = 0; i < n; i++) {
            for(int j = 0; j <= m; j++)
                Arrays.fill(dp[i][j], -1);
        }

        return findMaxOrder(0, m, k);
    }

    static int findMaxOrder(int cur, int burger, int fries) {
        if(cur == n)
            return 0;
        if(dp[cur][burger][fries] != -1)
            return dp[cur][burger][fries];

        int skip = findMaxOrder(cur + 1, burger, fries);

        int take = 0;
        int needBurger = orders[cur].burger;
        int needFries = orders[cur].fries;

        if(burger >= needBurger && fries >= needFries) {
            take = 1 + findMaxOrder(cur + 1, burger - needBurger, fries - needFries);
        }

        return dp[cur][burger][fries] = Math.max(skip, take);
    }
}
