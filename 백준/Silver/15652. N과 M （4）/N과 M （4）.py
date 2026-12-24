# 백준.15652.S3.N과 M (4) - 파이썬 풀이
# [포인트]
# - 파이썬 문법 알아두기
# - 피이썬은 웬만하면 소문자 혹은 snake case 로 이루어진다.

import sys


n, m = map(int, sys.stdin.readline().split())
sequence = [0] * m

def dfs(depth, start):
    if depth == m:
        sys.stdout.write(' '.join(map(str, sequence)) + '\n')
        return

    for i in range(start, n+1):
        sequence[depth] = i
        dfs(depth+1, i)


dfs(0, 1)