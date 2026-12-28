/*백준 31575.S3.도시와 비트코인  - cpp 풀이*/

#include <iostream> // 표준 입출력 스트림 사용 (std::cin, std::cout 등)
#include <vector>   // 동적 배열 자료구조 사용 (std::vector)

namespace {
    int n, m;
    std::vector<int> sequence; // 배열 크기를 입력 받기 전이므로 동적 크기의 배열 생성

    void dfs(int depth, int start) {
        if (depth == m) {
            for (int number : sequence) {
                std::cout << number << ' ';
            }
            std::cout << '\n';
            return;
        }

        for (int i = start; i <= n; i++) {
            sequence[depth] = i;
            dfs(depth + 1, i);
        }
    }
}

int main() {
    std::ios::sync_with_stdio(false); // C와 C++ 표준 입출력 간 동기화 해제 - 코딩테스트용으로 입출력 속도 향상을 위해서
    std::cin.tie(nullptr); // 입력 전 출력 버퍼의 자동 flush 해제 - 코딩테스트용으로 입출력 속도 향상을 위해서

    std::cin >> n >> m; // 정수 n, m을 순서대로 입력받음
    sequence.resize(m); // vector의 크기를 m으로 변경 (새 원소는 0으로 초기화)

    dfs(0, 1);

    return 0;
}