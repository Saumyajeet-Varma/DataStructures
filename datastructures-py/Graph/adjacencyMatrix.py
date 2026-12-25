class UndirectedAdjacencyMatrix:
    def unweighted_adjacency_matrix(self, vertices, edges):
        matrix = [[0] * (vertices + 1) for _ in range(vertices + 1)]
        for u, v, *rest in edges:
            matrix[u][v] = matrix[v][u] = 1
        return matrix

    def weighted_adjacency_matrix(self, vertices, edges):
        matrix = [[0] * (vertices + 1) for _ in range(vertices + 1)]
        for u, v, w in edges:
            matrix[u][v] = matrix[v][u] = w
        return matrix


class DirectedAdjacencyMatrix:
    def unweighted_adjacency_matrix(self, vertices, edges):
        matrix = [[0] * (vertices + 1) for _ in range(vertices + 1)]
        for u, v, *rest in edges:
            matrix[u][v] = 1
        return matrix

    def weighted_adjacency_matrix(self, vertices, edges):
        matrix = [[0] * (vertices + 1) for _ in range(vertices + 1)]
        for u, v, w in edges:
            matrix[u][v] = w
        return matrix
