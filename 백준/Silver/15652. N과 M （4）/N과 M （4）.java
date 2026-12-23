/** 백준 15652.S3.N과 M(4) **/
/*
* [체감 난이도]: 표기 그대로
* [포인트]
* - dfs 로 풀면 비내림차순이나 사전순 정렬 같은 조건을 신경쓰지 않아도 자동 정렬된 방식으로 출력됨
* 문제를 처음 읽고 정렬을 해야하나 고민했으나 필요없는 과정이었다.
* [주목할 표현]
* - M개를 고른 수열(M번의 선택 과정) -> 재귀 깊이
* */

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.StringTokenizer;


public class Main {

    private static int N;
    private static int M;
    private static int[] sequence;
    private static final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        sequence = new int[M];

        dfs(0, 1);

        bw.flush();
        bw.close();
        br.close();

    }

    private static void dfs(int depth, int start) throws IOException {

        if (depth == M) {
            for (int number : sequence) {
                bw.write(String.valueOf(number));
                bw.write(' ');
            }
            bw.newLine();
            return;
        }

        for (int i = start; i <= N; i++) {
            sequence[depth] = i;
            dfs(depth + 1, i);
        }
    }

}

/*== 문제 ==*/
/*
자연수 N과 M이 주어졌을 때, 아래 조건을 만족하는 길이가 M인 수열을 모두 구하는 프로그램을 작성하시오.

1부터 N까지 자연수 중에서 M개를 고른 수열
같은 수를 여러 번 골라도 된다.
고른 수열은 비내림차순이어야 한다.
길이가 K인 수열 A가 A1 ≤ A2 ≤ ... ≤ AK-1 ≤ AK를 만족하면, 비내림차순이라고 한다.
*/

/*== 입력 ==*/
 /*
 첫째 줄에 자연수 N과 M이 주어진다. (1 ≤ M ≤ N ≤ 8)
 */

/*== 출력 ==*/
/*
한 줄에 하나씩 문제의 조건을 만족하는 수열을 출력한다. 중복되는 수열을 여러 번 출력하면 안되며, 각 수열은 공백으로 구분해서 출력해야 한다.

수열은 사전 순으로 증가하는 순서로 출력해야 한다.
*/