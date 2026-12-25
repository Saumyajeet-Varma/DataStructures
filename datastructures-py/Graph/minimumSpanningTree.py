import heapq
from .disjointSet import DisjointSet


class MST:
    # Adjacency entries are (neighbor, weight); graph is undirected.
    def prims_algorithm(self, vertices, adj):
        visited = [False] * vertices
        heap = [(0, 0)]
        total, count = 0, 0
        while heap:
            weight, node = heapq.heappop(heap)
            if visited[node]:
                continue
            visited[node] = True
            total += weight
            count += 1
            for neighbor, edge_weight in adj[node]:
                if not visited[neighbor]:
                    heapq.heappush(heap, (edge_weight, neighbor))
        return total if count == vertices else -1

    # edges contain (u, v, weight)
    def kruskals_algorithm(self, vertices, edges):
        ds = DisjointSet(vertices)
        total, selected = 0, 0
        for u, v, weight in sorted(edges, key=lambda edge: edge[2]):
            if ds.find_parent(u) != ds.find_parent(v):
                ds.union_by_size(u, v)
                total += weight
                selected += 1
        return total if selected == vertices - 1 else (0 if vertices <= 1 else -1)
