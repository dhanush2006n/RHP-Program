import java.util.*;
class Sofa {
    int fsr, fsc, ssr, ssc;
    int moves;
    char dir;
    Sofa(int fsr, int fsc, int ssr, int ssc, char dir, int moves) {
        this.fsr = fsr;
        this.fsc = fsc;
        this.ssr = ssr;
        this.ssc = ssc;
        this.dir = dir;
        this.moves = moves;
    }
    static int m, n;
    static char[][] a;
    public static boolean valid(int r, int c) {
        return r >= 0 && r < m && c >= 0 && c < n && a[r][c] != 'H';
    }
    public static boolean free(int r, int c) {
        return valid(r, c) && valid(r, c + 1) && valid(r + 1, c) && valid(r + 1, c + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       m=sc.nextInt();
        n = sc.nextInt();
        int fsr = -1, fsc = -1, ssr = -1, ssc = -1;
        int tsr = -1, tsc = -1, ttr = -1, ttc = -1;
        a = new char[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                String token = sc.next();
                a[i][j] = token.charAt(0);
                if (a[i][j] == 's') {
                    if (fsr == -1) {
                        fsr = i; fsc = j;
                    } else {
                        ssr = i; ssc = j;
                    }
                }
                if (a[i][j] == 'S') {
                    if (tsr == -1) {
                        tsr = i; tsc = j;
                    } else {
                        ttr = i; ttc = j;
                    }
                }
            }
        }
        int sindex = (fsr != ssr) ? 1 : 0;
        char sdir = (sindex == 0) ? 'H' : 'V';
        boolean[][][] vis = new boolean[m][n][2];
        Queue<Sofa> q = new LinkedList<>();
        int startR = Math.min(fsr, ssr);
        int startC = Math.min(fsc, ssc);
        vis[startR][startC][sindex] = true;
        q.offer(new Sofa(fsr, fsc, ssr, ssc, sdir, -1));
        while (!q.isEmpty()) {
            Sofa cur = q.poll();
            boolean nm = (cur.fsr == tsr && cur.fsc == tsc && cur.ssr == ttr && cur.ssc == ttc);
            boolean fm = (cur.fsr == ttr && cur.fsc == ttc && cur.ssr == tsr && cur.ssc == tsc);
            if (nm || fm) {
                System.out.println(cur.moves);
                return;
            }
            int in = cur.dir == 'H' ? 0 : 1;
            int nfsr = cur.fsr - 1;
            int nssr = cur.ssr - 1;
            if (valid(nfsr, cur.fsc) && valid(nssr, cur.ssc)) {
                int vr = Math.min(nfsr, nssr);
                int vc = Math.min(cur.fsc, cur.ssc);
                if (!vis[vr][vc][in]) {
                    vis[vr][vc][in] = true;
                    q.offer(new Sofa(nfsr, cur.fsc, nssr, cur.ssc, cur.dir, 1 + cur.moves));
                }
            }
            int ofsr = cur.fsr + 1;
            int ossr = cur.ssr + 1;
            if (valid(ofsr, cur.fsc) && valid(ossr, cur.ssc)) {
                int vr = Math.min(ofsr, ossr);
                int vc = Math.min(cur.fsc, cur.ssc);
                if (!vis[vr][vc][in]) {
                    vis[vr][vc][in] = true;
                    q.offer(new Sofa(ofsr, cur.fsc, ossr, cur.ssc, cur.dir, 1 + cur.moves));
                }
            }
            int nfsc = cur.fsc - 1;
            int nssc = cur.ssc - 1;
            if (valid(cur.fsr, nfsc) && valid(cur.ssr, nssc)) {
                int vr = Math.min(cur.fsr, cur.ssr);
                int vc = Math.min(nfsc, nssc);
                if (!vis[vr][vc][in]) {
                    vis[vr][vc][in] = true;
                    q.offer(new Sofa(cur.fsr, nfsc, cur.ssr, nssc, cur.dir, 1 + cur.moves));
                }
            }
            int ofsc = cur.fsc + 1;
            int ossc = cur.ssc + 1;
            if (valid(cur.fsr, ofsc) && valid(cur.ssr, ossc)) {
                int vr = Math.min(cur.fsr, cur.ssr);
                int vc = Math.min(ofsc, ossc);
                if (!vis[vr][vc][in]) {
                    vis[vr][vc][in] = true;
                    q.offer(new Sofa(cur.fsr, ofsc, cur.ssr, ossc, cur.dir, 1 + cur.moves));
                }
            }
            int r = Math.min(cur.fsr, cur.ssr);
            int c = Math.min(cur.fsc, cur.ssc);
            if (cur.dir == 'H') {
                if (r + 1 < m && free(r, c)) {
                    if (!vis[r][c][1]) {
                        vis[r][c][1] = true;
                        q.offer(new Sofa(r, c, r + 1, c, 'V', 1 + cur.moves));
                    }
                }
                if (r - 1 >= 0 && free(r - 1, c)) {
                    if (!vis[r - 1][c][1]) {
                        vis[r - 1][c][1] = true;
                        q.offer(new Sofa(r - 1, c, r, c, 'V', 1 + cur.moves));
                    }
                }
            } else {
                if (c + 1 < n && free(r, c)) {
                    if (!vis[r][c][0]) {
                        vis[r][c][0] = true;
                        q.offer(new Sofa(r, c, r, c + 1, 'H', 1 + cur.moves));
                    }
                }
                if (c - 1 >= 0 && free(r, c - 1)) {
                    if (!vis[r][c - 1][0]) {
                        vis[r][c - 1][0] = true;
                        q.offer(new Sofa(r, c - 1, r, c, 'H', 1 + cur.moves));
                    }
                }
            }
        }
        System.out.println("Impossible");
    }
}
