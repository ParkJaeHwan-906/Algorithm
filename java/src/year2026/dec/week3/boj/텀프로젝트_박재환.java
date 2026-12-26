package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 텀프로젝트_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n;
    static int[] arr;
    static String init(BufferedReader br) throws IOException {
        StringBuilder result = new StringBuilder();

        StringTokenizer st;
        int tc = Integer.parseInt(br.readLine().trim());
        while(tc-- > 0) {
            n = Integer.parseInt(br.readLine().trim());

            arr = new int[n + 1];
            st = new StringTokenizer(br.readLine().trim());
            for(int i = 1; i <= n; i++)
                arr[i] = Integer.parseInt(st.nextToken());

            result.append(solution()).append('\n');
        }

        return result.toString();
    }

    static int count;
    static int[] checked;
    static int solution() {
        count = 0;
        checked = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            if(checked[i] == 2)
                continue;
            isAvailableGroup(i);
        }
        return n - count;
    }

    static void isAvailableGroup(int start) {
        int cur = start;
        while(checked[cur] == 0) {
            checked[cur] = 1;
            cur = arr[cur];
        }

        if(checked[cur] == 1) {
            count++;
            for(int i = arr[cur]; i != cur; i = arr[i])
                count++;
        }

        cur = start;
        while(checked[cur] == 1) {
            checked[cur] = 2;
            cur = arr[cur];
        }
    }
}
