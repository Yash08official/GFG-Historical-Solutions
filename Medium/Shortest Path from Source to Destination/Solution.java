
class Solution {
public:
    vector<int> shortestPath(vector<vector<vector<int>>>& adj,
                             int src, int dest) {
        int n = adj.size();
        const long long INF = LLONG_MAX;

        vector<long long> dist(n + 1, INF);

        priority_queue<
            pair<long long, int>,
            vector<pair<long long, int>>,
            greater<pair<long long, int>>
        > pq;

        // Dijkstra from destination
        dist[dest] = 0;
        pq.push({0, dest});

        while (!pq.empty()) {
            auto [d, u] = pq.top();
            pq.pop();

            if (d != dist[u]) continue;

            for (auto& edge : adj[u - 1]) {
                int v = edge[0];
                int w = edge[1];

                if (d + w < dist[v]) {
                    dist[v] = d + w;
                    pq.push({dist[v], v});
                }
            }
        }

        if (dist[src] == INF)
            return {-1};

        // Reconstruct lexicographically smallest shortest path
        vector<int> ans;
        int current = src;
        ans.push_back(current);

        while (current != dest) {
            int nextNode = -1;

            for (auto& edge : adj[current - 1]) {
                int v = edge[0];
                int w = edge[1];

                if (dist[current] == w + dist[v]) {
                    if (nextNode == -1 || v < nextNode) {
                        nextNode = v;
                    }
                }
            }

            if (nextNode == -1)
                return {-1};

            ans.push_back(nextNode);
            current = nextNode;
        }

        return ans;
    }
};
