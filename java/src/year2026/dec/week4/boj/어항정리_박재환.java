package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 어항정리_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, k;
    static int[] arr;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        arr = new int[n];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            arr[i] = Integer.parseInt(st.nextToken());

        return solution();
    }

    static int solution() {
        int count = 0;
        while(!isSatisfy()) {
            count++;
            // 0. 보충
            step1();
            // 1. 말기
            step2();
            // 2. 접기
            step3();
        }
        return count;
    }

    static void step1() { add(); }

    static void add() {
        int min = Integer.MAX_VALUE;

        for(int i : arr)
            min = Math.min(min, i);

        for(int i = 0; i < n; i++) {
            if(arr[i] == min)
                arr[i]++;
        }
    }

    static void step2() {
        int[][] rolled = roll();
        distribute(rolled);
    }

    static int[][] roll() {
        int[][] rolled = new int[n][n];

        for(int i = 0; i < n; i++)
            rolled[0][i] = arr[i];

        // 가장 왼쪽 어항을 그 오른쪽 어항에 올림
        rolled[1][1] = rolled[0][0];
        rolled[0][0] = 0;

        int startY = 1;
        int w = 1;
        int h = 2;
        int r = n - 2;

        while(r >= h) {
            int nextStartY = startY + w;

            // 90도 회전
            for(int x = 0; x < h; x++) {
                for(int y = 0; y < w; y++) {
                    int nx = w - y;
                    int ny = nextStartY + x;
                    rolled[nx][ny] = rolled[x][startY + y];
                    rolled[x][startY + y] = 0;
                }
            }

            int nextW = h;
            int nextH = w + 1;

            r -= h;
            startY = nextStartY;
            w = nextW;
            h = nextH;
        }

        return rolled;
    }

    static void distribute(int[][] board) {
        int[] dx = {1, 0};
        int[] dy = {0, 1};

        int h = board.length;
        int w = board[0].length;
        int[][] acc = new int[h][w];
        for(int x = 0; x < h; x++) {
            for(int y = 0; y < w; y++) {
                if(board[x][y] == 0)
                    continue;

                for(int dir = 0; dir < 2; dir++) {
                    int nx = x + dx[dir];
                    int ny = y + dy[dir];

                    if(nx >= h || ny >= w || board[nx][ny] == 0)
                        continue;

                    int d = Math.abs(board[x][y] - board[nx][ny]) / 5;

                    if(board[x][y] > board[nx][ny]) {
                        acc[x][y] -= d;
                        acc[nx][ny] += d;
                    } else {
                        acc[x][y] += d;
                        acc[nx][ny] -= d;
                    }
                }
            }
        }

        for(int x = 0; x < h; x++) {
            for(int y = 0; y < w; y++)
                board[x][y] += acc[x][y];
        }

        int[] newArr = new int[n];
        int id = 0;
        for(int y = 0; y < w && id < n; y++) {
            for(int x = 0; x < h && id < n; x++) {
                if(board[x][y] == 0)
                    continue;
                newArr[id++] = board[x][y];
            }
        }

        arr = newArr;
    }

    static void step3() {
        int[][] folded = fold();
        distribute(folded);
    }

    static int[][] fold() {
        int[][] folded1 = new int[2][n / 2];
        for(int i = n / 2; i < n; i++)
            folded1[0][i - (n / 2)] = arr[i];
        for(int i = 0; i < n / 2; i++)
            folded1[1][(n / 2) - i - 1] = arr[i];

        int[][] folded2 = new int[4][n / 4];
        for (int x = 0; x < 2; x++) {
            for (int y = n / 4; y < n / 2; y++)
                folded2[x][y - n / 4] = folded1[x][y];
        }
        for (int x = 0; x < 2; x++) {
            for (int y = 0; y < n / 4; y++) {
                int nx = 3 - x;
                int ny = n / 4 - y - 1;
                folded2[nx][ny] = folded1[x][y];
            }
        }

        return folded2;
    }

    static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }

    static boolean isSatisfy() {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i : arr) {
            min = Math.min(min, i);
            max = Math.max(max, i);
        }
        return max - min <= k;
    }
}
