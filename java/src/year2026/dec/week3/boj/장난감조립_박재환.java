package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 장난감조립_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static List<int[]>[] connections;
    static int[] inDegree;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        n = Integer.parseInt(br.readLine().trim());
        m = Integer.parseInt(br.readLine().trim());

        connections = new List[n + 1];
        for(int i = 1; i <= n; i++)
            connections[i] = new ArrayList<>();

        inDegree = new int[n + 1];                          // [i]를 사용하는 상위 부품의 개수
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            connections[a].add(new int[] {b, c});           // a 를 만드는 데, b가 c개 필요하다
            inDegree[b]++;
        }

        return solution();
    }

    static String solution() {
        List<Integer> basicItems = findBasicItems();

        int[] needs = new int[n + 1];                       // 완제품을 만드는 데 필요한 i의 개수
        needs[n] = 1;                                       // 완제품 1개

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(n);

        while(!q.isEmpty()) {
            int cur = q.poll();
            for(int[] next : connections[cur]) {
                int nextId = next[0];
                int nextCount = next[1];
                needs[nextId] += (needs[cur] * nextCount);
                if(--inDegree[nextId] == 0)
                    q.offer(nextId);
            }
        }

        return getResult(needs, basicItems);
    }

    static String getResult(int[] needs, List<Integer> basicItems) {
        Collections.sort(basicItems);
        StringBuilder sb = new StringBuilder();
        for(int id : basicItems) {
            sb.append(id).append(' ').append(needs[id]).append('\n');
        }
        return sb.toString();
    }

    static List<Integer> findBasicItems() {
        List<Integer> basicItems = new ArrayList<>();
        for(int i = 1; i <= n; i++) {
            if(connections[i].isEmpty())
                basicItems.add(i);
        }
        return basicItems;
    }
}
