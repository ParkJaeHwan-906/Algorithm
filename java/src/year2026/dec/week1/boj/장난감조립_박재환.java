package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 장난감조립_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static int[][] parts;                       // [x] 를 만들기 위해 [y] 가 z 개 필요하다
    static int[] indegrees;                     // [i] 를 필요로 하는 부품이 z 개 있다
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());
        m = Integer.parseInt(br.readLine().trim());

        parts = new int[n + 1][n + 1];
        indegrees = new int[n + 1];
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            if(parts[x][y] == 0) {
                indegrees[y]++;             // y 번 부품을 필요로 하는 부품의 수
            }
            parts[x][y] += z;
        }

        return solution();
    }

    static String solution() {
        int[] count = new int[n + 1];       // n 을 만들기 위해 필요한 모든 부품의 수
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            if (indegrees[i] == 0)
                q.offer(i);
        }

        count[n] = 1;
        boolean[] basic = new boolean[n + 1];
        while(!q.isEmpty()) {
            int cur = q.poll();
            boolean isBasic = true;
            for(int next = 1; next <= n; next++) {
                if(parts[cur][next] == 0)
                    continue;
                isBasic = false;
                count[next] += (count[cur] * parts[cur][next]);
                if(--indegrees[next] == 0)
                    q.offer(next);
            }
            if(isBasic)
                basic[cur] = true;
        }

        return getResult(count, basic);
    }

    static String getResult(int[] count, boolean[] basic) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            if(basic[i])
                sb.append(i).append(' ').append(count[i]).append('\n');
        }
        return sb.toString();
    }
}
