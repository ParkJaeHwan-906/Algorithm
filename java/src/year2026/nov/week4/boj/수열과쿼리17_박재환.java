package year2026.nov.week4.boj;

import java.util.*;
import java.io.*;

public class 수열과쿼리17_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int CHANGE = 1;
    static final int QUERY = 2;

    static int n, m;
    static int[] arr;
    static int[] tree;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());

        arr = new int[n];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            arr[i] = Integer.parseInt(st.nextToken());

        tree = new int[4 * n];
        buildTree(1, 0, n - 1);
        StringBuilder sb = new StringBuilder();
        m = Integer.parseInt(br.readLine().trim());
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            if (type == CHANGE) {
                int a = Integer.parseInt(st.nextToken()) - 1;
                int b = Integer.parseInt(st.nextToken());
                update(1, 0, n - 1, a, b);
            } else if (type == QUERY) {
                int a = Integer.parseInt(st.nextToken()) - 1;
                int b = Integer.parseInt(st.nextToken()) - 1;
                int result = query(1, 0, n - 1, a, b);
                sb.append(result).append('\n');
            }
        }
        return sb.toString();
    }

    static void buildTree(int id, int l, int r) {
        if(l == r) {
            tree[id] = arr[l];
            return;
        }
        int mid = l + (r - l) / 2;
        buildTree(2 * id, l, mid);
        buildTree(2 * id + 1, mid + 1, r);
        tree[id] = Math.min(tree[2 * id], tree[2 * id + 1]);
    }

    static void update(int id, int l, int r, int idx, int v) {
        if(idx < l || r < idx)
            return;
        if(l == r) {
            tree[id] = v;
            return;
        }

        int mid = l + (r - l) / 2;
        update(2 * id, l, mid, idx, v);
        update(2 * id + 1, mid + 1, r, idx, v);
        tree[id] = Math.min(tree[2 * id], tree[2 * id + 1]);
    }

    static int query(int id, int l, int r, int s, int e) {
        if(e < l || r < s)
            return Integer.MAX_VALUE;
        if (s <= l && r <= e)
            return tree[id];
        int mid = l + (r - l) / 2;
        return Math.min(
                query(2 * id, l, mid, s, e),
                query(2 * id + 1, mid + 1, r, s, e)
        );
    }
}
