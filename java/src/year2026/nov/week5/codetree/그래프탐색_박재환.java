package year2026.nov.week5.codetree;

import java.util.*;

public class 그래프탐색_박재환 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        List<Integer>[] connections = new List[n + 1];
        for(int i = 0; i <= n; i++)
            connections[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            connections[a].add(b);
            connections[b].add(a);
        }

        System.out.print(solution(connections));
    }

    static int solution(List<Integer>[] connections) {
        boolean[] visited = new boolean[connections.length];
        return findAdjNodes(1, visited, connections) - 1;
    }

    static int findAdjNodes(int cur, boolean[] visited, List<Integer>[] connections) {
        visited[cur] = true;

        int count = 1;
        for (int next : connections[cur]) {
            if (visited[next])
                continue;
            count += findAdjNodes(next, visited, connections);
        }

        return count;
    }
}
