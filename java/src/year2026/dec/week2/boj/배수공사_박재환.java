package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 배수공사_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static class Pipe {
        int length;
        int count;
        Pipe(int length, int count) {
            this.length = length;
            this.count = count;
        }
    }

    static int n, x;
    static Pipe[] pipes;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        x = Integer.parseInt(st.nextToken());

        pipes = new Pipe[n];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            pipes[i] = new Pipe(
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()));
        }

        return solution();
    }

    static int solution() {
        int[] dp = new int[x + 1];
        dp[0] = 1;

        for(Pipe pipe : pipes) {
            for(int len = x; len >= 0; len--) {
                for(int c = 1; c <= pipe.count; c++) {
                    int nextLen = len + pipe.length * c;
                    if(nextLen > x)
                        break;
                    dp[nextLen] += dp[len];
                }
            }
        }

        return dp[x];
    }
}
