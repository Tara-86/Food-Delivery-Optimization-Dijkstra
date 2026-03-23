import java.util.*;

// Class for storing node and its distance
class Node implements Comparable<Node> {
    int vertex;
    int distance;

    Node(int vertex, int distance) {
        this.vertex = vertex;
        this.distance = distance;
    }

    // For priority queue (min heap)
    public int compareTo(Node other) {
        return this.distance - other.distance;
    }
}

public class FoodDeliveryOptimization {

    static final int INF = Integer.MAX_VALUE;

    // Dijkstra Algorithm Function
    public static void dijkstra(int[][] graph, int source, int destination) {

        int V = graph.length;

        int[] dist = new int[V];        // stores shortest distances
        int[] parent = new int[V];      // stores path
        boolean[] visited = new boolean[V]; // tracks visited nodes

        // Initialize values
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        dist[source] = 0;

        // Priority Queue for minimum distance selection
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();
            int u = current.vertex;

            // Skip if already visited
            if (visited[u]) continue;
            visited[u] = true;

            // Check all neighbors
            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 && !visited[v]) {

                    int newDist = dist[u] + graph[u][v];

                    // Relaxation step
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = u;
                        pq.add(new Node(v, dist[v]));
                    }
                }
            }
        }

        // Output
        System.out.println("Minimum Distance: " + dist[destination]);
        System.out.print("Shortest Path: ");
        printPath(parent, destination);
    }

    // Function to print path using parent array
    public static void printPath(int[] parent, int node) {
        if (node == -1) return;
        printPath(parent, parent[node]);
        System.out.print(node + " ");
    }

    public static void main(String[] args) {

        // Graph representation (distance matrix)
        int[][] graph = {
            {0, 4, 0, 0, 0, 0},
            {4, 0, 2, 5, 0, 0},
            {0, 2, 0, 1, 3, 0},
            {0, 5, 1, 0, 2, 6},
            {0, 0, 3, 2, 0, 4},
            {0, 0, 0, 6, 4, 0}
        };

        int source = 0;        // Restaurant
        int destination = 4;   // Customer

        dijkstra(graph, source, destination);
    }
}
