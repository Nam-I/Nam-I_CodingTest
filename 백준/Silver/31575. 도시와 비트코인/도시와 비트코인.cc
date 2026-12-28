/*백준 31575.S3.도시와 비트코인  - cpp 풀이*/

#include <iostream> // 표준 입출력
#include <vector>   // 동적 배열
#include <queue>    // 큐 자료구조
#include <utility>  // std::pair 등 유틸리티 기능

namespace {
    int n, m;
    std::vector<std::vector<int>> map;
    constexpr int DX[] = {0, 1}; // 하, 우
    constexpr int DY[] = {1, 0}; // 하, 우

    bool bfs() {
        std::queue<std::pair<int, int>> queue;
        queue.emplace(0, 0); // emplace(): 큐 내부에서 객체를 직접 생성하여 삽입 (임시 객체 생성 방지)

        while (!queue.empty()) {
            const auto [x, y] = queue.front(); // 구조적 바인딩(Structured Binding)
            queue.pop();

            if (x == n - 1 && y == m - 1) {
                return true;
            }

            for (int i = 0; i < 2; i++) {
                const int nx = x + DX[i];
                const int ny = y + DY[i];

                if (nx < n && ny < m) { // 하, 우 로만 이동하므로 음수 좌표는 발생하지 않음
                    if (map[ny][nx] == 1) {
                        queue.emplace(nx, ny);
                        map[ny][nx] = 0;
                    }
                }
            }
        }

        return false;
    }

}

int main() {
    std::ios::sync_with_stdio(false); // C(scanf, printf)와 C++(cin, cout) 표준 입출력 간 동기화 해제
    std::cin.tie(nullptr);           // cin과 cout의 연결을 해제하여 입력 전 불필요한 자동 flush 방지

    std::cin >> n >> m;

    map.resize(m, std::vector<int>(n));

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            std::cin >> map[i][j]; //cin이 공백 구분과 정수 변환을 자동으로 처리해 줌
        }
    }

    std::cout << (bfs() ? "Yes\n" : "No\n"); // <<가 삼항 연산자 ?:보다 우선순위가 높음. // Java, CPP 에서 작은따옴표 -> 문자, 큰따옴표 -> 문자열


}
