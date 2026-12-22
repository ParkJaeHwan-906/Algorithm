package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class 반복수열_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, p;
    static int init(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        n = Integer.parseInt(st.nextToken());
        p = Integer.parseInt(st.nextToken());
        return solution();
    }

    static int solution() {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> history = new HashMap<>();

        int idx = 0;
        list.add(n);
        history.put(n, idx++);
        while(idx < Integer.MAX_VALUE) {
            String prev = String.valueOf(list.get(idx - 1));
            int sum = 0;
            for(char c : prev.toCharArray()) {
                int num = c - '0';
                sum += ((int)Math.pow(num, p));
            }

            if(history.containsKey(sum))
                return history.get(sum);

            list.add(sum);
            history.put(sum, idx++);
        }

        return -1;
    }
}
