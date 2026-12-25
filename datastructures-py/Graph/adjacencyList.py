class UndirectedAdjacencyList:
    def unweighted_adjacency_list(self, vertices, edges):
        adj = [[] for _ in range(vertices + 1)]
        for u, v, *rest in edges:
            adj[u].append(v)
            adj[v].append(u)
        return adj

    def weighted_adjacency_list(self, vertices, edges):
        adj = [[] for _ in range(vertices + 1)]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        return adj


class DirectedAdjacencyList:
    def unweighted_adjacency_list(self, vertices, edges):
        adj = [[] for _ in range(vertices + 1)]
        for u, v, *rest in edges:
            adj[u].append(v)
        return adj

    def weighted_adjacency_list(self, vertices, edges):
        adj = [[] for _ in range(vertices + 1)]
        for u, v, w in edges:
            adj[u].append((v, w))
        return adj
