import java.util.*;
class RabbitAndCarrotV2{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        sc.nextLine();
        char[][] matrix = new char[R][C];
        int rr = -1; int rc = -1; int cr = -1; int cc = -1;
        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {-1, -1}, {-1, 1}, {1, -1},{1, 1}};
        for(int i=0; i<R; i++){
            String s = sc.nextLine();
            int j =0;
            for(char ch : s.toCharArray()){
                if(ch != ' '){
                    matrix[i][j] = ch;
                    if(ch == 'R'){
                        rr = i;
                        rc = j;
                    }
                    if(ch =='C'){
                        cr = i;
                        cc = j;
                    }
                    j++;
                }
            }
        }
        Queue<int[]> queue = new LinkedList<>();
        int t[] = {rr,rc};
        queue.add(t);
        matrix[rr][rc] = '2';
        int dist = 0;

        while(!queue.isEmpty()){
            int size = queue.size();
            for(int k=0; k<size; k++){
                int[] current = queue.poll();
                int r = current[0];
                int c = current[1];
                if(r==cr && c == cc){
                    System.out.println(dist);
                    return;
                }
                else{
                    for(int d[] : dir){
                        int nr = r + d[0];
                        int nc = c + d[1];
                        
                        if (nr >= 0 && nc >= 0 && nr < R && nc < C && (matrix[nr][nc] == '0' || matrix[nr][nc] == 'C') && matrix[nr][nc] != '2'){
                            matrix[nr][nc] = '2';
                            queue.add(new int[]{nr,nc});
                        }
                    }
                }
            }
            dist++;
        }
        System.out.println(-1);
        sc.close();

    }
}
