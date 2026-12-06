from collections import defaultdict

class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        routes = defaultdict(list)
        diff = defaultdict(int)

        for u, v in pairs:
            routes[u].append(v)
            diff[u] += 1
            diff[v] -= 1

        origin = pairs[0][0]
        for node, val in diff.items():
            if val == 1:
                origin = node
                break

        stack = [origin]
        seq = []

        while stack:
            top = stack[-1]
            if routes[top]:
                stack.append(routes[top].pop())
            else:
                seq.append(stack.pop())

        res = []
        for idx in range(len(seq) - 1, 0, -1):
            res.append([seq[idx], seq[idx - 1]])

        return res