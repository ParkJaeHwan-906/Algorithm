package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 평범한배낭2_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static class Item {
        int weight;
        int satisfy;
        int count;

        Item(int weight, int satisfy, int count) {
            this.weight = weight;
            this.satisfy = satisfy;
            this.count = count;
        }
    }

    static int n, m;
    static Item[] items;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        items = new Item[n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            items[i] = new Item(
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken())
            );
        }

        return solution();
    }

    static int solution() {
        int[] dp = new int[m + 1];
        for (Item item : items) {
            int remaining = Math.min(item.count, m / item.weight);
            int group = 1;
            while (remaining > 0) {
                int count = Math.min(group, remaining);
                int weight = item.weight * count;
                int satisfy = item.satisfy * count;
                for (int capacity = m; capacity >= weight; capacity--) {
                    dp[capacity] = Math.max(
                            dp[capacity],
                            dp[capacity - weight] + satisfy
                    );
                }
                remaining -= count;
                group *= 2;
            }
        }
        return dp[m];
    }

}
