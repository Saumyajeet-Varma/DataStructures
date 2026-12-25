from collections import deque


class GraphBFS:
    def bfs(self, vertices, adj, start=0):
        result, visited = [], [False] * vertices
        queue = deque([start])
        visited[start] = True
        while queue:
            node = queue.popleft()
            result.append(node)
            for neighbor in adj[node]:
                if not visited[neighbor]:
                    visited[neighbor] = True
                    queue.append(neighbor)
        return result


class GraphDFS:
    def dfs(self, vertices, adj, start=0):
        result, visited = [], [False] * vertices

        def helper(node):
            visited[node] = True
            result.append(node)
            for neighbor in adj[node]:
                if not visited[neighbor]:
                    helper(neighbor)

        helper(start)
        return result
