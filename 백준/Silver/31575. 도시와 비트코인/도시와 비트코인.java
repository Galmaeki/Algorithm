import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static int x, y;
    static boolean[][] arr;
    static boolean[][] v;
    static int[][] dir = {{0, 1},{1, 0}};

    public static void main(String[] args) throws IOException {
        boolean a = false;
        StringTokenizer st = new StringTokenizer(br.readLine());
        Queue<Dir> q = new LinkedList<>();

        x = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());

        arr = new boolean[y][x];
        v = new boolean[y][x];

        for (int i = 0; i < y; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < x; j++) {
                arr[i][j] = st.nextToken().equals("1");
            }
        }

        q.offer(new Dir(0,0));
        v[0][0] = true;

        while (!q.isEmpty()){
            Dir n = q.poll();

            if (n.x == x-1 && n.y == y-1) {
                a = true;
                break;
            }

            for (int[] i : dir) {
                int nx = n.x + i[0];
                int ny = n.y+ i[1];

                if (nx<0||nx>=x||ny<0||ny>=y)
                    continue;

                if (!arr[ny][nx])
                    continue;

                if (v[ny][nx])
                    continue;

                v[ny][nx] = true;
                q.offer(new Dir(nx,ny));
            }
        }

        System.out.println(a?"Yes":"No");
    }

    static class Dir{
        int x,y;
        Dir(int x,int y){
            this.x = x;
            this.y = y;
        }
    }
}