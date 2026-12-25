class DisjointSet:
    def __init__(self, n):
        self.rank = [0] * (n + 1)
        self.size = [1] * (n + 1)
        self.parent = list(range(n + 1))

    def find_parent(self, node):
        if self.parent[node] != node:
            self.parent[node] = self.find_parent(self.parent[node])
        return self.parent[node]

    def union_by_rank(self, u, v):
        pu, pv = self.find_parent(u), self.find_parent(v)
        if pu == pv:
            return
        if self.rank[pu] > self.rank[pv]:
            self.parent[pv] = pu
        elif self.rank[pu] < self.rank[pv]:
            self.parent[pu] = pv
        else:
            self.parent[pv] = pu
            self.rank[pu] += 1

    def union_by_size(self, u, v):
        pu, pv = self.find_parent(u), self.find_parent(v)
        if pu == pv:
            return
        if self.size[pu] >= self.size[pv]:
            self.parent[pv] = pu
            self.size[pu] += self.size[pv]
        else:
            self.parent[pu] = pv
            self.size[pv] += self.size[pu]
