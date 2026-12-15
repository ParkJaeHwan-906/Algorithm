package year2026.dec.week2.boj;

import java.util.*;
import java.io.*;

public class _0만들기_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final char SKIP = ' ';
    static final char PLUS = '+';
    static final char MINUS = '-';

    static int n;
    static String init(BufferedReader br) throws IOException {
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine().trim());
        while(tc-- > 0) {
            n = Integer.parseInt(br.readLine().trim());
            sb.append(solution()).append('\n');
        }

        return sb.toString();
    }

    static String solution() {
        StringBuilder sb = new StringBuilder();
        makeExpression(0, new char[n - 1], sb);
        return sb.toString();
    }

    static void makeExpression(int id, char[] expressions, StringBuilder sb) {
        if(id == n - 1) {
            String result = calc(expressions);
            if(result != null)
                sb.append(result).append('\n');
            return;
        }

        expressions[id] = SKIP;
        makeExpression(id + 1, expressions, sb);
        expressions[id] = PLUS;
        makeExpression(id + 1, expressions, sb);
        expressions[id] = MINUS;
        makeExpression(id + 1, expressions, sb);
    }

    static String calc(char[] expressions) {
        StringBuilder sb = new StringBuilder();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++)
            arr[i] = (i + 1);

        int sum = 0;
        int numId = 0;
        int expressionId = 0;
        char prevExpression = 0;
        while(numId < n) {
            StringBuilder num = new StringBuilder();
            sb.append(arr[numId]);
            num.append(arr[numId++]);
            while(expressionId < n - 1 && expressions[expressionId] == SKIP) {
                sb.append(SKIP);
                sb.append(arr[numId]);
                num.append(arr[numId++]);
                expressionId++;
            }
            if(prevExpression == PLUS) {
                sum += Integer.parseInt(num.toString());
            } else if(prevExpression == MINUS) {
                sum -= Integer.parseInt(num.toString());
            } else {
                sum = Integer.parseInt(num.toString());
            }

            if(expressionId < n - 1) {
                sb.append(expressions[expressionId]);
                prevExpression = expressions[expressionId++];
            }
        }

        return sum == 0 ? sb.toString() : null;
    }
}
