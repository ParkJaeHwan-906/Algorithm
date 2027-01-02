package year2026.dec.week4.boj;

import java.util.*;
import java.io.*;

public class 뭉쳐야산다_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int CHANGE = 1;
    static final int PRINT = 2;

    static int n, q;
    static Set<Integer>[] sets;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());

        sets = new Set[n];
        for(int i = 0; i < n; i++) {
            sets[i] = new HashSet<>();
            st = new StringTokenizer(br.readLine().trim());
            int j = Integer.parseInt(st.nextToken());
            while(j-- > 0)
                sets[i].add(Integer.parseInt(st.nextToken()));
        }

        StringBuilder result = new StringBuilder();
        while(q-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            if(type == CHANGE) {
                change(st);
            } else if(type == PRINT) {
                result.append(print(st)).append('\n');
            }
        }

        return result.toString();
    }

    static void change(StringTokenizer st) {
        int aId = Integer.parseInt(st.nextToken()) - 1;
        Set<Integer> aSet = sets[aId];

        int bId = Integer.parseInt(st.nextToken()) - 1;
        Set<Integer> bSet = sets[bId];

        if(aSet.size() > bSet.size()) {
            aSet.addAll(bSet);
            bSet.clear();
        } else {
            bSet.addAll(aSet);
            sets[aId] = bSet;
            aSet.clear();
            sets[bId] = aSet;
        }
    }

    static int print(StringTokenizer st) {
        int id = Integer.parseInt(st.nextToken()) - 1;
        return sets[id].size();
    }
}
