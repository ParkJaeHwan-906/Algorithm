package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 리모컨_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static int n, m;
    static boolean[] buttons;
    static int init(BufferedReader br) throws IOException {
        n = Integer.parseInt(br.readLine().trim());
        m = Integer.parseInt(br.readLine().trim());

        buttons = new boolean[10];
        Arrays.fill(buttons, true);
        if(m > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            for (int i = 0; i < m; i++) {
                int channel = Integer.parseInt(st.nextToken());
                buttons[channel] = false;
            }
        }

        return solution();
    }

    static int solution() {
        int minCount = Math.abs(n - 100);

        for (int depth = 0; depth < minCount; depth++) {
            int lower = n - depth;
            int upper = n + depth;
            if (lower >= 0 && isAvailable(String.valueOf(lower))) {
                int digitCount = String.valueOf(lower).length();
                minCount = Math.min(minCount, digitCount + depth);
            }
            if (isAvailable(String.valueOf(upper))) {
                int digitCount = String.valueOf(upper).length();
                minCount = Math.min(minCount, digitCount + depth);
            }
        }

        return minCount;
    }

    static boolean isAvailable(String channel) {
        for(char c : channel.toCharArray()) {
            if(!buttons[(c - '0')])
                return false;
        }
        return true;
    }
}
