# 백준.31575.S3.도시와 비트코인 - 파이썬 풀이

import sys
from collections import deque

n, m = map(int, sys.stdin.readline().split())
grid = [list(map(int, sys.stdin.readline().split())) for _ in range(m)]
DX = (0, 1) # 하, 우 # 내부 값 변경 없으므로 python에서는 튜플로 선언(메모리 사용량이 리스트 대비 상대적으로 적음)
DY = (1, 0) # 하, 우

def bfs() -> bool:
    queue = deque()
    queue.append((0, 0))

    while queue:
        x, y = queue.popleft()

        if x == n - 1 and y == m - 1:
            return True

        for i in range(2):
            nx, ny = x + DX[i], y + DY[i]

            if 0 <= nx < n and 0 <= ny < m: # python 은 연쇄 비교(Chained Comparison)를 지원함
                if grid[ny][nx] == 1:
                    queue.append((nx, ny))
                    grid[ny][nx] = 0

    return False

sys.stdout.write('Yes\n' if bfs() else 'No\n') # 파이썬식 삼항 연산자 '참일_때의_값 if 조건 else 거짓일_때의_값'