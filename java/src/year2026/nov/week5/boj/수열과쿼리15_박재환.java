package year2026.nov.week5.boj;

import java.util.*;
import java.io.*;

public class 수열과쿼리15_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int UPDATE = 1;
    static final int QUERY = 2;

    static class Command {
        int type;
        int id;
        int value;

        Command(int type) {
            this.type = type;
        }

        Command(int type, int id, int value) {
            this.type = type;
            this.id = id;
            this.value = value;
        }
    }

    static int n;
    static int[] arr;
    static Queue<Command> commands;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        n = Integer.parseInt(br.readLine().trim());

        arr = new int[n];
        st = new StringTokenizer(br.readLine().trim());
        for(int i = 0; i < n; i++)
            arr[i] = Integer.parseInt(st.nextToken());

        int m = Integer.parseInt(br.readLine().trim());
        commands = new ArrayDeque<>();
        while(m-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            if(type == UPDATE) {
                int id = Integer.parseInt(st.nextToken()) - 1;
                int value = Integer.parseInt(st.nextToken());
                commands.offer(new Command(type, id, value));
            } else if(type == QUERY) {
                commands.offer(new Command(type));
            }
        }

        return solution();
    }

    static class Node {
        int id;
        int value;

        Node(int id, int value) {
            this.id = id;
            this.value = value;
        }

        int getId() {
            return this.id + 1;
        }
    }

    static Node[] tree;
    static String solution() {
        StringBuilder sb = new StringBuilder();

        tree = new Node[4 * n];
        build(1, 0, n - 1);

        while(!commands.isEmpty()) {
            Command cmd = commands.poll();
            if(cmd.type == UPDATE) {
                update(1, 0, n - 1, cmd.id, cmd.value);
            } else if(cmd.type == QUERY) {
                sb.append(query()).append('\n');
            }
        }

        return sb.toString();
    }

    static void build(int id, int l, int r) {
        if(l == r) {
            tree[id] = new Node(l, arr[l]);
            return;
        }

        int mid = l + (r - l) / 2;
        build(2 * id, l, mid);
        build(2 * id + 1, mid + 1, r);
        tree[id] = compare(tree[2 * id], tree[2 * id + 1]);
    }

    static void update(int id, int l, int r, int targetId, int targetValue) {
        if(l > targetId || r < targetId)
            return;
        if(l == r) {
            tree[id] = new Node(targetId, targetValue);
            return;
        }

        int mid = l + (r - l) / 2;
        update(2 * id, l, mid, targetId, targetValue);
        update(2 * id + 1, mid + 1, r, targetId, targetValue);
        tree[id] = compare(tree[2 * id], tree[2 * id + 1]);
    }

    static int query() {
        return tree[1].getId();
    }

    static Node compare(Node a, Node b) {
        if(a.value == b.value)
            return new Node(Math.min(a.id, b.id), a.value);
        return a.value > b.value
                ? new Node(b.id, b.value) : new Node(a.id, a.value);
    }
}
