from collections import deque


class UsingBFS:
    # Kahn's algorithm; empty list means a directed cycle exists.
    def topo_sort(self, vertices, edges):
        adj = [[] for _ in range(vertices)]
        indegree = [0] * vertices
        for u, v in edges:
            adj[u].append(v)
            indegree[v] += 1
        queue = deque(i for i in range(vertices) if indegree[i] == 0)
        topo = []
        while queue:
            node = queue.popleft()
            topo.append(node)
            for neighbor in adj[node]:
                indegree[neighbor] -= 1
                if indegree[neighbor] == 0:
                    queue.append(neighbor)
        return topo if len(topo) == vertices else []


class UsingDFS:
    def topo_sort(self, vertices, edges):
        adj = [[] for _ in range(vertices)]
        for u, v in edges:
            adj[u].append(v)
        state = [0] * vertices  # 0=unvisited, 1=active, 2=done
        stack = []

        def dfs(node):
            state[node] = 1
            for neighbor in adj[node]:
                if state[neighbor] == 1:
                    return False
                if state[neighbor] == 0 and not dfs(neighbor):
                    return False
            state[node] = 2
            stack.append(node)
            return True

        for node in range(vertices):
            if state[node] == 0 and not dfs(node):
                return []
        return stack[::-1]
