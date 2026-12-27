package year2026.dec.week3.boj;

import java.util.*;
import java.io.*;

public class IPv6_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static String ipv6;
    static String init(BufferedReader br) throws IOException {
        ipv6 = br.readLine().trim();
        return solution();
    }

    static String solution() {
        recoverContinuousZero();             // :: 복구
        String[] tempArr = ipv6.split(":");
        recoverCompressZero(tempArr);               // 0 압축 복구
        return getIpv6Address(tempArr);
    }

    static void recoverCompressZero(String[] arr) {
        for(int i = 0; i < arr.length; i++) {
            StringBuilder temp = new StringBuilder(arr[i]);

            if(temp.length() == 0)          // :: 는 다음 step 에서 처리
                continue;

            while(temp.length() < 4)
                temp.insert(0, '0');
            arr[i] = temp.toString();
        }
    }

    static void recoverContinuousZero() {
        int doubleColon = ipv6.indexOf("::");
        if (doubleColon == -1)
            return;

        String left = ipv6.substring(0, doubleColon);
        String right = ipv6.substring(doubleColon + 2);

        int groupCount = 0;
        if (!left.isEmpty())
            groupCount += left.split(":").length;
        if (!right.isEmpty())
            groupCount += right.split(":").length;

        int zeroCount = 8 - groupCount;
        StringBuilder result = new StringBuilder();
        if (!left.isEmpty())
            result.append(left).append(':');

        for (int i = 0; i < zeroCount; i++) {
            if (i > 0)
                result.append(':');
            result.append('0');
        }

        if (!right.isEmpty())
            result.append(':').append(right);

        ipv6 = result.toString();
    }

    static String getIpv6Address(String[] arr) {
        StringBuilder ipv6 = new StringBuilder();
        for(String str : arr)
            ipv6.append(str).append(':');
        ipv6.setLength(39);
        return ipv6.toString();
    }
}
