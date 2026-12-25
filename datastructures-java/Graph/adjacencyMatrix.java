import java.util.*;

class UndirectedAdjacencyMatrix {
    public int[][] unweightedAdjacencyMatrix(int vertices, List<int[]> edges) {
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = 1;
            matrix[edge[1]][edge[0]] = 1;
        }
        return matrix;
    }

    public int[][] weightedAdjacencyMatrix(int vertices, List<int[]> edges) {
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = edge[2];
            matrix[edge[1]][edge[0]] = edge[2];
        }
        return matrix;
    }
}

class DirectedAdjacencyMatrix {
    public int[][] unweightedAdjacencyMatrix(int vertices, List<int[]> edges) {
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) matrix[edge[0]][edge[1]] = 1;
        return matrix;
    }

    public int[][] weightedAdjacencyMatrix(int vertices, List<int[]> edges) {
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) matrix[edge[0]][edge[1]] = edge[2];
        return matrix;
    }
}
