package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 왕위계승_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static String founder;
    static Map<String, List<String>> children;
    static Map<String, Integer> parents;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        founder = br.readLine().trim();

        children = new HashMap<>();
        parents = new HashMap<>();
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine().trim());
            String child = st.nextToken();
            String parent1 = st.nextToken();
            String parent2 = st.nextToken();
            children.computeIfAbsent(parent1, k -> new ArrayList<>()).add(child);
            children.computeIfAbsent(parent2, k -> new ArrayList<>()).add(child);
            parents.putIfAbsent(parent1, 0);
            parents.putIfAbsent(parent2, 0);
            parents.put(child, 2);
        }

        Map<String, Double> scores = solution();

        String candidate = null;
        double maxScore = -1.0;

        for (int i = 0; i < m; i++) {
            String name = br.readLine().trim();
            double score = scores.getOrDefault(name, 0.0);

            if (maxScore < score) {
                candidate = name;
                maxScore = score;
            }
        }

        return candidate;
    }

    static Map<String, Double> solution() {
        Queue<String> q = new ArrayDeque<>();
        Map<String, Double> scores = new HashMap<>();

        for (String name : parents.keySet()) {
            if (parents.get(name) == 0)
                q.offer(name);
        }

        scores.put(founder, 1.0);
        while (!q.isEmpty()) {
            String cur = q.poll();

            if(!children.containsKey(cur))
                continue;

            for (String child : children.get(cur)) {
                scores.put(child,
                        scores.getOrDefault(child, 0.0)
                                + scores.getOrDefault(cur, 0.0) / 2
                );

                parents.put(child, parents.get(child) - 1);
                if (parents.get(child) == 0)
                    q.offer(child);
            }
        }

        return scores;
    }
}
