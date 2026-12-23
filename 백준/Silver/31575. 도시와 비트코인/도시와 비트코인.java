/** 백준 31575.S3.도시와 비트코인  - 정답 안보고 1차 풀이 **/

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;
import java.util.Deque;

public class Main {

    private static int N;
    private static int M;
    private static int[][] map;
    private static Deque<int[]> deque = new ArrayDeque<>();
    private static final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    private static final int[] dx = {0, 1}; // 하, 우
    private static final int[] dy = {1, 0}; // 하, 우


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[M][N];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] current = {0, 0};
        deque.addLast(current);

        while(!deque.isEmpty()) {
            current = deque.pollFirst();

            if (current[0] == N-1 && current[1] == M-1) {
                bw.write("Yes\n");
                break;
            }

            for (int i = 0; i < 2; i++) {
                int x = current[0] + dx[i];
                int y = current[1] + dy[i];

                if (x >= 0 && y >= 0 && x < N && y < M ) {
                    if (map[y][x] == 1) {
                        deque.addLast(new int[] {x, y});
                        map[y][x] = 0;
                    }
                }
            }
        }

        if (current[0] != N-1 || current[1] != M-1) { bw.write("No\n"); }

        bw.flush();
        bw.close();
        br.close();

    }
}