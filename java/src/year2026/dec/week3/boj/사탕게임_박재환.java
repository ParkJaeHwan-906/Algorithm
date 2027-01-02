package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 사탕게임_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int[] dx = {0, 1};
    static final int[] dy = {1, 0};

    static int n;
    static char[][] board;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());

        board = new char[n][n];
        for(int x = 0; x < n; x++) {
            String line = br.readLine().trim();
            for(int y = 0; y < n; y++)
                board[x][y] = line.charAt(y);
        }

        return solution();
    }

    static int solution() {
        int maxGainValue = 0;
        for(int x = 0; x < n; x++) {
            for(int y = 0; y < n; y++) {
                maxGainValue = Math.max(maxGainValue, findMaxGainValue(x, y));
            }
        }

        return maxGainValue;
    }

    static int findMaxGainValue(int x, int y) {
        int maxGainValue = 0;
        for(int dir = 0; dir < 2; dir++) {
            int nx = x + dx[dir];
            int ny = y + dy[dir];

            if(isNotBoard(nx, ny))
                continue;

            swap(x, y, nx, ny);         // 스왑
            maxGainValue = Math.max(maxGainValue, getGainValue());
            swap(x, y, nx, ny);         // 복구
        }

        return maxGainValue;
    }

    private static boolean isNotBoard(int x, int y) {
        return x < 0 || y < 0 || x >= n || y >= n;
    }

    private static void swap(int x1, int y1, int x2, int y2) {
        char temp = board[x1][y1];
        board[x1][y1] = board[x2][y2];
        board[x2][y2] = temp;
    }

    private static int getGainValue() {
        int maxGainValue = 0;

        // row
        for(int x = 0; x < n; x++) {
            int gainValue = 1;
            for(int y = 1; y < n; y++) {
                if(board[x][y - 1] == board[x][y]) {
                    gainValue++;
                } else {
                    maxGainValue = Math.max(maxGainValue, gainValue);
                    gainValue = 1;
                }
            }
            maxGainValue = Math.max(maxGainValue, gainValue);
        }

        // col
        for(int y = 0; y < n; y++) {
            int gainValue = 1;
            for(int x = 1; x < n; x++) {
                if(board[x - 1][y] == board[x][y]) {
                    gainValue++;
                } else {
                    maxGainValue = Math.max(maxGainValue, gainValue);
                    gainValue = 1;
                }
            }
            maxGainValue = Math.max(maxGainValue, gainValue);
        }

        return maxGainValue;
    }
}
