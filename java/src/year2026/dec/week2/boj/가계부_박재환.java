package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class 가계부_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int ADD = 1;
    static final int QUERY = 2;

    static int n, q;
    static long[] tree;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());

        set();
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            if(type == ADD) {
                add(st);
            } else if(type == QUERY) {
                result.append(query(st)).append('\n');
            }
        }

        return result.toString();
    }

    static void set() {
        tree = new long[4 * (n + 1)];       // 1 - based
    }

    static void add(StringTokenizer st) {
        int day = Integer.parseInt(st.nextToken());
        int value = Integer.parseInt(st.nextToken());

        update(1, 1, n, day, value);
    }

    static void update(int id, int l, int r, int day, int value) {
        if(l > day || r < day)
            return;

        if(l == r) {
            tree[id] += value;
            return;
        }

        int mid = l + (r - l) / 2;
        update(2 * id, l, mid, day, value);
        update(2 * id + 1, mid + 1, r, day, value);
        tree[id] = tree[2 * id] + tree[2 * id + 1];
    }

    static long query(StringTokenizer st) {
        int s = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        return query(1, 1, n, s, e);
    }

    static long query(int id, int l, int r, int s, int e) {
        if(e < l || s > r)
            return 0;

        if(s <= l && e >= r) {
            return tree[id];
        }

        int mid = l + (r - l) / 2;
        return query(2 * id, l, mid, s, e) + query(2 * id + 1, mid + 1, r, s, e);
    }
}
