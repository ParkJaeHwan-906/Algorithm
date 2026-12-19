package year2026.dec.week1.boj;

import java.util.*;
import java.io.*;

public class 파일합치기3_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int k;
    static PriorityQueue<Long> pq;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine().trim());
        while(tc-- > 0) {
            k = Integer.parseInt(br.readLine().trim());
            pq = new PriorityQueue<>(Long::compareTo);
            st = new StringTokenizer(br.readLine().trim());
            for(int i = 0; i < k; i++)
                pq.offer(Long.parseLong(st.nextToken()));
            sb.append(solution()).append('\n');
        }
        return sb.toString();
    }

    static long solution() {
        long totalCost = 0;
        while(pq.size() > 1) {
            long a = pq.poll();
            long b = pq.poll();
            totalCost += (a + b);
            pq.add(a + b);
        }
        return totalCost;
    }
}
