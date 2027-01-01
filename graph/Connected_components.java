
import java.util.*;

public class Connected_components{

    public static class Edge {
        int src;
        int des;
        int wt;

        Edge(int s, int d, int w) {
            this.src = s;
            this.des = d;
            this.wt = w;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[2].add(new Edge(2, 3, 8));
        graph[3].add(new Edge(3, 4, 2));
        graph[4].add(new Edge(4, 0, 3));

        graph[2].add(new Edge(2, 1, 1));
        graph[3].add(new Edge(3, 2, 8));
        graph[4].add(new Edge(4, 3, 2));
    }

    public static void bfs(ArrayList<Edge>[] graph) {

        boolean[] vis = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {

            if (!vis[i]) {
                bfsHelper(graph, i, vis);
            }
        }
    }

    public static void bfsHelper(ArrayList<Edge>[] graph,
                                 int start, boolean[] vis) {

        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        vis[start] = true;

        while (!q.isEmpty()) {

            int curr = q.remove();

            System.out.print(curr + " ");

            for (int i = 0; i < graph[curr].size(); i++) {

                Edge e = graph[curr].get(i);

                if (!vis[e.des]) {
                    q.add(e.des);
                    vis[e.des] = true;
                }
            }
        }
    }

    public static void main(String args[]) {

        int V = 5;

        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        bfs(graph);
    }
}
