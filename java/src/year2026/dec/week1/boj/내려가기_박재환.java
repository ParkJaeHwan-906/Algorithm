package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 내려가기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static int[][] board;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());

        board = new int[n][3];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            for(int j = 0; j < 3; j++)
                board[i][j] = Integer.parseInt(st.nextToken());
        }

        return solution();
    }

    static int[] min;
    static int[] max;
    static String solution() {
        min = board[0].clone();
        max = board[0].clone();

        for(int row = 1; row < n; row++) {
            int[] nextMax = new int[3];
            int[] nextMin = new int[3];

            nextMax[0] = board[row][0] + Math.max(max[0], max[1]);
            nextMax[1] = board[row][1] + Math.max(max[0], Math.max(max[1], max[2]));
            nextMax[2] = board[row][2] + Math.max(max[1], max[2]);

            nextMin[0] = board[row][0] + Math.min(min[0], min[1]);
            nextMin[1] = board[row][1] + Math.min(min[0], Math.min(min[1], min[2]));
            nextMin[2] = board[row][2] + Math.min(min[1], min[2]);

            min = nextMin;
            max = nextMax;
        }

        int maxResult = Math.max(max[0], Math.max(max[1], max[2]));
        int minResult = Math.min(min[0], Math.min(min[1], min[2]));

        return String.format("%d %d", maxResult, minResult);
    }
}
