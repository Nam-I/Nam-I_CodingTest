/** 백준 31575.S3.도시와 비트코인  - 문제 풀이를 통해 성능 개선한 2차 풀이 **/

/*
 * [체감 난이도]: 적절한 난이도 BFS 에 익숙하다면 어렵지 않게 풀 수 있음
 * [포인트]
 * - 문제에서 딱히 특이한 부분은 없었고 실무를 고려해 꼭 필요한 부분만 노출할 수 있도록 설계
 *
 * [주목할 표현]
 * - 가중치나 이동 비용에 대한 언급 없음 → 가중치 기반 최단 경로 알고리즘 불필요
 * - 목적지에 도달할 수 있는지 판단 → BFS 또는 DFS
 * - 오른쪽과 아래쪽으로만 이동 → 탐색 방향 제한
 * */

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.StringTokenizer;


public class Main {

    private static int n; // 재할당 가능한 일반 변수 - 소문자
    private static int m;
    private static int[][] map;

    private static final int[] DX = {0, 1}; // 하, 우 // 재할당 하지 않는 배열 - 대문자
    private static final int[] DY = {1, 0}; // 하, 우


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        map = new int[m][n];

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < n; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        bw.write(bfs() ? "Yes" : "No");
        bw.flush();
        bw.close();
        br.close();

    }

    private static boolean bfs() {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            if (current[0] == n -1 && current[1] == m -1) {
                return true;
            }

            for (int i = 0; i < 2; i++) {
                int nx = current[0] + DX[i];
                int ny = current[1] + DY[i];

                if (nx >= 0 && nx < n && ny >= 0 && ny < m) {
                    if (map[ny][nx] == 1) {
                        queue.offer(new int[]{nx, ny});
                        map[ny][nx] = 0;
                    }
                }
            }
        }

        return false;
    }
}

/*== 문제 ==*/
/*
전날에 비해 비트코인의 시세가 백만원이나 오른 어느 아침, 진우는 거래소에 가서 비트코인을 매도하려고 한다. 현재 비트코인의 시세가 점점 떨어지고 있기 때문에 진우는 최대한 빨리 거래소에 가야 한다.

도시는 가로 N, 세로 M 크기의 격자 모양으로 이루어졌다. 진우는 북서쪽 끝에 있고 거래소는 남동쪽 끝에 있다.
도시의 일부 구역은 공터 또는 도로라서 진우가 지나갈 수 있지만, 어떤 구역은 건물이 있어서 진우가 갈 수 없다.

진우는 최대한 빨리 거래소에 가야 하므로, 동쪽(오른쪽) 또는 남쪽(아래쪽)으로만 이동하여 거래소로 도착할 수 있어야 한다.
진우를 도와 거래소로 갈 수 있는지 구하는 프로그램을 작성하여라. 진우의 현재 위치가 거래소일 수 있다.
*/

/*== 입력 ==*/
/*
첫 번째 줄에 도시의 가로 크기 N과 세로 크기 M이 주어진다.

두 번째 줄부터 M개의 줄에는 도시의 형태를 나타내는 N개의 정수가 공백을 사이에 두고 주어진다. 각 칸이 1인 경우 진우가 갈 수 있는 칸을 의미하고 0인 경우 진우가 갈 수 없는 칸을 의미한다.

왼쪽 위의 끝 칸과 오른쪽 아래의 끝 칸은 모두 1이다.
 */

/*== 출력 ==*/
/*
첫 번째 줄에 진우가 거래소로 갈 수 있으면 Yes를, 그렇지 않으면 No를 출력한다.
*/