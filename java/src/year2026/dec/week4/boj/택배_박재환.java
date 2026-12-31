package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 택배_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int INF = Integer.MAX_VALUE / 2;

    static int n, m;
    static int[][] board;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], INF);
            board[i][i] = 0;
        }
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken()) - 1;
            int b = Integer.parseInt(st.nextToken()) - 1;
            int cost = Integer.parseInt(st.nextToken());
            board[a][b] = cost;
            board[b][a] = cost;
        }

        return solution();
    }

    static class FindRouteResult {
        int[] costs;
        int[] prev;

        FindRouteResult(int[] costs, int[] prev) {
            this.costs = costs;
            this.prev = prev;
        }
    }

    static String solution() {
        StringBuilder resultStr = new StringBuilder();
        for(int i = 0; i < n; i++) {
            FindRouteResult findRouteResult = findRoute(i);
            resultStr.append(makeRecovery(i, findRouteResult)).append('\n');
        }
        return resultStr.toString();
    }

    static FindRouteResult findRoute(int start) {
        int[] costs = new int[n];
        int[] prev = new int[n];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        Arrays.fill(costs, INF);

        pq.offer(new int[] {start, 0});
        costs[start] = 0;
        prev[start] = -1;

        while(!pq.isEmpty()) {
            int[] data = pq.poll();
            int cur = data[0];
            int curCost = data[1];

            if(costs[cur] < curCost)
                continue;

            for(int next = 0; next < n; next++) {
                if(board[cur][next] == INF)
                    continue;
                int nextCost = curCost + board[cur][next];
                if(costs[next] > nextCost) {
                    costs[next] = nextCost;
                    prev[next] = cur;
                    pq.offer(new int[] {next, costs[next]});
                }
            }
        }

        return new FindRouteResult(costs, prev);
    }

    static String makeRecovery(int start, FindRouteResult findRouteResult) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            if(i == start) {
                sb.append('-').append(' ');
                continue;
            }
            sb.append(findFirstNode(findRouteResult.prev, i)).append(' ');
        }
        return sb.toString();
    }

    static int findFirstNode(int[] prev, int cur) {
        while(prev[prev[cur]] != -1) {
            cur = prev[cur];
        }
        return cur + 1;
    }
}
