package year2026.dec.week2.codetree;

import java.util.*;
import java.io.*;

public class 코디의향수공방_박재환 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print(init(br));
        br.close();
    }

    static final int SET = 1;
    static final int ADD = 2;
    static final int DEL = 3;
    static final int BLAND = 4;
    static final int COMPOSE = 5;

    static final int INF = Integer.MAX_VALUE / 2;

    static class Component {
        int value;
        boolean removed;

        Component(int value) {
            this.value = value;
            this.removed = false;
        }

        Component(int value, boolean removed) {
            this.value = value;
            this.removed = removed;
        }

        void remove() {
            this.removed = true;
        }
    }

    static int n;
    static List<Component> components;
    static String init(BufferedReader br) throws IOException {
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            if(type == SET)
                set(st);
            else if(type == ADD)
                add(st);
            else if(type == DEL)
                sb.append(del(st)).append('\n');
            else if(type == BLAND)
                sb.append(bland(st)).append('\n');
            else if(type == COMPOSE)
                sb.append(compose(st)).append('\n');
        }

        return sb.toString();
    }

    static void set(StringTokenizer st) {
        n = Integer.parseInt(st.nextToken());

        components = new ArrayList<>();
        components.add(new Component(-1, true));
        for(int i = 1; i <= n; i++) {
            components.add(new Component(
                    Integer.parseInt(st.nextToken()))
            );
        }
    }

    static void add(StringTokenizer st) {
        components.add(new Component(
                Integer.parseInt(st.nextToken())
        ));
    }

    static int del(StringTokenizer st) {
        int idx = Integer.parseInt(st.nextToken());

        if(idx < 1 || idx >= components.size())
            return -1;

        Component component = components.get(idx);
        if(component.removed)
            return -1;

        component.remove();
        return component.value;
    }

    static int bland(StringTokenizer st) {
        int k = Integer.parseInt(st.nextToken());
        int[] available = new int[k + 1];
        Arrays.fill(available, INF);

        available[0] = 0;
        for(int i = 1; i < components.size(); i++) {
            Component component = components.get(i);

            if(component.removed)
                continue;

            for(int v = component.value; v <= k; v++) {
                available[v] = Math.min(available[v], available[v - component.value] + 1);
            }
        }

        return available[k] == INF ? -1 : available[k];
    }

    static int compose(StringTokenizer st) {
        int k = Integer.parseInt(st.nextToken());

        List<Integer> usableComponents = usableComponents();
        usableComponents.sort(Integer::compareTo);

        int totalCaseCount = 0;
        for(int i = 0; i < usableComponents.size(); i++) {
            for(int j = 0; j < usableComponents.size(); j++) {
                int a = usableComponents.get(i);
                int b = usableComponents.get(j);

                int target = k - (a + b);
                int idx = findNeedComponentIdx(usableComponents, target);

                totalCaseCount += usableComponents.size() - idx;
            }
        }

        return totalCaseCount;
    }

    static List<Integer> usableComponents() {
        List<Integer> usableComponents = new ArrayList<>();

        for(Component component : components) {
            if(component.removed)
                continue;

            usableComponents.add(component.value);
        }

        return usableComponents;
    }

    static int findNeedComponentIdx(List<Integer> list, int target) {
        int l = 0, r = list.size();
        while(l < r) {
            int mid = l + (r - l) / 2;
            if(list.get(mid) < target) {            // target 보다 mid 값이 작음 (후보X)
                l = mid + 1;
            } else {                                // target 보다 mid 값이 크거나 같음 (후보O)
                r = mid;
            }
        }
        return l;
    }
}
