import java.util.*;

class GraphBFS {
    public List<Integer> bfs(int vertices, List<List<Integer>> adj, int start) {
        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;
        while (!queue.isEmpty()) {
            int node = queue.remove();
            result.add(node);
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return result;
    }
}

class GraphDFS {
    private void dfsHelper(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> result) {
        visited[node] = true;
        result.add(node);
        for (int neighbor : adj.get(node))
            if (!visited[neighbor]) dfsHelper(neighbor, adj, visited, result);
    }

    public List<Integer> dfs(int vertices, List<List<Integer>> adj, int start) {
        List<Integer> result = new ArrayList<>();
        dfsHelper(start, adj, new boolean[vertices], result);
        return result;
    }
}
