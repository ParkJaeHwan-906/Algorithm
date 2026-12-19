package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 트리의지름_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static class Node {
        int id;
        int dist;

        Node(int id, int dist) {
            this.id = id;
            this.dist = dist;
        }
    }

    static int v;
    static List<Node>[] connections;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st;
        v = Integer.parseInt(br.readLine().trim());

        connections = new List[v + 1];
        for (int i = 1; i <= v; i++) {
            connections[i] = new ArrayList<>();
        }

        for (int i = 0; i < v; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int cur = Integer.parseInt(st.nextToken());
            while (true) {
                int next = Integer.parseInt(st.nextToken());

                if (next == -1)
                    break;

                int dist = Integer.parseInt(st.nextToken());
                connections[cur].add(new Node(next, dist));
            }
        }
        return solution();
    }

    static int maxDist;
    static int maxNode;
    static int solution() {
        maxDist = 0;
        boolean[] visited = new boolean[v + 1];
        findLongestPath(1, visited);

        int start = maxNode;
        maxDist = 0;
        visited = new boolean[v + 1];
        findLongestPath(start, visited);
        return maxDist;
    }

    static void findLongestPath(int start, boolean[] visited) {
        Deque<Node> stack = new ArrayDeque<>();

        stack.push(new Node(start, 0));
        visited[start] = true;

        while(!stack.isEmpty()) {
            Node cur = stack.pop();
            if(cur.dist > maxDist) {
                maxDist = cur.dist;
                maxNode = cur.id;
            }

            for(Node node : connections[cur.id]) {
                if(visited[node.id])
                    continue;
                visited[node.id] = true;
                stack.push(new Node(node.id, cur.dist + node.dist));
            }
        }
    }
}
