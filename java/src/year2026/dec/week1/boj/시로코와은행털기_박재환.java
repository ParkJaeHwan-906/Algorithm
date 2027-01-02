package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 시로코와은행털기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, k, x;
    static int[][] person;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        x = Integer.parseInt(st.nextToken());

        person = new int[n][2];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            person[i][0] = Integer.parseInt(st.nextToken());
            person[i][1] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static int solution() {
        // [지금까지 뽑은 인원][힘의 합]
        boolean[][] dp = new boolean[k + 1][(k * x + 1)];

        dp[0][0] = true;
        for(int p = 0; p < n; p++) {
            int a = person[p][0];
            for(int i = k - 1; i >= 0; i--) {
                for(int j = 0; j + a <= (k * x); j++) {
                    if(dp[i][j])
                        dp[i + 1][j + a] = true;
                }
            }
        }

        return getResult(dp);
    }

    static int getResult(boolean[][] dp) {
        int max = 0;
        for (int i = 0; i <= k * x; i++) {
            if (dp[k][i]) {
                int b = k * x - i;
                max = Math.max(max, i * b);
            }
        }
        return max;
    }
}
