public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(true);

        graph.addEdge("Astana", "Almaty", 1200.0);
        graph.addEdge("Astana", "Karaganda", 200.0);
        graph.addEdge("Karaganda", "Balkhash", 380.0);
        graph.addEdge("Balkhash", "Almaty", 600.0);
        graph.addEdge("Astana", "Shymkent", 1500.0);
        graph.addEdge("Almaty", "Shymkent", 700.0);

        System.out.println("=== Тестирование BFS ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Astana");
        Vertex<String> targetBfs = graph.getVertex("Shymkent");

        if (bfs.hasPathTo(targetBfs)) {
            System.out.print("Путь BFS: ");
            System.out.println(bfs.pathTo(targetBfs));
        }

        System.out.println("\n=== Тестирование Дейкстры ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Astana");
        Vertex<String> targetDijkstra = graph.getVertex("Almaty");

        if (dijkstra.hasPathTo(targetDijkstra)) {
            System.out.print("Кратчайший путь: ");
            System.out.println(dijkstra.pathTo(targetDijkstra));
            System.out.println("Дистанция: " + dijkstra.getShortestDistance("Almaty") + " км");
        }
    }
}