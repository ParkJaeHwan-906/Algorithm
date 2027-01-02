package year2026.dec.week4.leetcode.NumberofOperationstoMakeNetworkConnected_박재환;

public class NumberofOperationstoMakeNetworkConnected_박재환 {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int n = 4;
        int[][] connections = {{0, 1}, {0, 2}, {1, 2}};
        System.out.println(solution.makeConnected(n, connections));

        n = 6;
        connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}};
        System.out.println(solution.makeConnected(n, connections));

        n = 6;
        connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}};
        System.out.println(solution.makeConnected(n, connections));
    }
}

class Solution {
    int n;
    int[] parents;
    public int makeConnected(int n, int[][] connections) {
        set(n);
        int notUsed = 0;
        int edges = 0;
        for(int[] connection : connections) {
            if(union(connection[0], connection[1])) {
                if(++edges == n - 1)
                    return 0;
            } else {
                notUsed++;
            }
        }
        return notUsed < (n - 1 - edges) ? -1 : (n - 1 - edges);
    }

    void set(int n) {
        this.n = n;
        make();
    }

    void make() {
        parents = new int[n];
        for(int i = 0; i < n; i++)
            parents[i] = i;
    }

    int find(int a) {
        if(parents[a] == a)
            return a;
        return parents[a] = find(parents[a]);
    }

    boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if(rootA == rootB)
            return false;
        parents[rootA] = rootB;
        return true;
    }
}