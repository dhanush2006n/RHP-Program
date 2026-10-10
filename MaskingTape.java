import java.io.*;
import java.util.*;

public class Main {
    static class Query { int t, x; char c; Query(int t, int x, char c) { this.t = t; this.x = x; this.c = c; } }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        if (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        Query[] queries = new Query[Q];
        boolean[] hasTile = new boolean[N + 2];
        for (int i = 0; i < Q; i++) {
            if (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            if (t == 1) {
                int x = Integer.parseInt(st.nextToken());
                queries[i] = new Query(1, x, ' ');
                hasTile[x] = !hasTile[x];
            } else {
                queries[i] = new Query(2, 0, st.nextToken().charAt(0));
            }
        }
        char[] ans = new char[N + 2];
        int[] nextUncolored = new int[N + 2];
        for (int i = 1; i <= N + 1; i++) nextUncolored[i] = i;
        int filled = 0;
        for (int i = Q - 1; i >= 0 && filled < N; i--) {
            if (queries[i].t == 1) {
                hasTile[queries[i].x] = !hasTile[queries[i].x];
            } else {
                char color = queries[i].c;
                int curr = findNext(1, nextUncolored);
                while (curr <= N) {
                    if (!hasTile[curr]) {
                        ans[curr] = color;
                        filled++;
                        nextUncolored[curr] = curr + 1; 
                    }
                    curr = findNext(curr + 1, nextUncolored);
                }
            }
        }
        StringBuilder sb = new StringBuilder(N);
        for (int j = 1; j <= N; j++) sb.append(ans[j] == 0 ? 'a' : ans[j]);
        System.out.println(sb.toString());
    }
    private static int findNext(int i, int[] nextUncolored) {
        if (i >= nextUncolored.length) return i;
        if (nextUncolored[i] == i) return i;
        return nextUncolored[i] = findNext(nextUncolored[i], nextUncolored);
    }
}
