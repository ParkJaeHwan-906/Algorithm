package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 전구_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static int[] lights;
    static int[] switches;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;

        n = Integer.parseInt(br.readLine().trim());

        switches = new int[n + 1];
        st = new StringTokenizer(br.readLine().trim());
        for (int i = 1; i <= n; i++)
            switches[i] = Integer.parseInt(st.nextToken());

        lights = new int[n + 1];
        st = new StringTokenizer(br.readLine().trim());
        for (int i = 1; i <= n; i++) {
            int light = Integer.parseInt(st.nextToken());
            lights[light] = i;
        }

        return solution();
    }

    static String solution() {
        List<Integer> lis = new ArrayList<>();
        int[] rank = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            int num = lights[switches[i]];
            int insertId = findInsertId(num, lis);
            if(insertId == lis.size()) {
                lis.add(num);
            } else {
                lis.set(insertId, num);
            }
            rank[i] = insertId;
        }

        List<Integer> selected = new ArrayList<>();
        int len = lis.size() - 1;
        for (int i = n; i >= 1 && len >= 0; i--) {
            if (rank[i] == len) {
                selected.add(switches[i]);
                len--;
            }
        }

        Collections.sort(selected);
        StringBuilder sb = new StringBuilder();
        sb.append(lis.size()).append('\n');
        for (int switchNumber : selected) {
            sb.append(switchNumber).append(' ');
        }

        return sb.toString();
    }

    static int findInsertId(int num, List<Integer> list) {
        int l = 0, r = list.size();

        /**
         *  num 보다 크거나 같은 가장 작 위치 찾기
         */
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(list.get(mid) >= num)
                r = mid;
            else
                l = mid + 1;
        }

        return l;
    }
}
