import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<Vertex<V>, Double> distances;
    private final PriorityQueue<VertexNode<V>> priorityQueue;

    private static class VertexNode<V> implements Comparable<VertexNode<V>> {
        Vertex<V> vertex;
        double distance;

        VertexNode(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(VertexNode<V> o) {
            return Double.compare(this.distance, o.distance);
        }
    }

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(graph.getVertex(sourceData));
        this.distances = new HashMap<>();
        this.priorityQueue = new PriorityQueue<>();

        if (this.source != null) {
            dijkstra(graph);
        }
    }

    private void dijkstra(WeightedGraph<V> graph) {
        for (Vertex<V> v : graph.getVertices().values()) {
            distances.put(v, Double.MAX_VALUE);
        }

        distances.put(source, 0.0);
        priorityQueue.add(new VertexNode<>(source, 0.0));

        while (!priorityQueue.isEmpty()) {
            VertexNode<V> current = priorityQueue.poll();
            Vertex<V> currentVertex = current.vertex;

            if (current.distance > distances.get(currentVertex)) continue;

            for (Map.Entry<Vertex<V>, Double> entry : currentVertex.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDist = distances.get(currentVertex) + weight;

                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    edgeTo.put(neighbor, currentVertex);
                    priorityQueue.add(new VertexNode<>(neighbor, newDist));
                }
            }
        }
    }

    public double getShortestDistance(V targetData) {
        Vertex<V> target = edgeTo.keySet().stream()
                .filter(v -> v.getData().equals(targetData))
                .findFirst().orElse(null);

        if (target == null && source.getData().equals(targetData)) return 0.0;
        return target != null ? distances.get(target) : Double.MAX_VALUE;
    }
}