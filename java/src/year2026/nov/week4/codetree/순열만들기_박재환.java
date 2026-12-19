package year2026.nov.week4.codetree;

import java.util.*;

public class 순열만들기_박재환 {
    static int n;
    static int[][] grid;
    static int result;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        result = Integer.MIN_VALUE;
        findMaxSelect(0, new boolean[n], Integer.MAX_VALUE);
        System.out.print(result);
    }

    static void findMaxSelect(int depth, boolean[] used, int curMin) {
        if(depth == n) {
            result = Math.max(curMin, result);
            return;
        }

        for(int i = 0; i < n; i++) {
            if(used[i])
                continue;
            used[i] = true;
            findMaxSelect(depth + 1, used, Math.min(curMin, grid[depth][i]));
            used[i] = false;
        }
    }
}
