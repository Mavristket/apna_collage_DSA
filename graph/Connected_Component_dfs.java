import java.util.*;
public class Connected_Component_dfs{
    public static class Edge{
        int src;
        int dest;
        int wt;
        Edge(int s,int d,int w){
            this.src=s;
            this.dest=d;
            this.wt=w;
        }
    }
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,5));
        graph[1].add(new Edge(1,0,5));
        graph[1].add(new Edge(1,2,1));
        graph[2].add(new Edge(2,1,1));
        graph[3].add(new Edge(3,4,2));
        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,3));
        graph[5].add(new Edge(5,4,3));
        graph[6].add(new Edge(6,7,1));
        graph[7].add(new Edge(7,6,1));
    }
    public static void dfs(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                dfsHelper(graph,i,vis);
            }
        }
    }
    public static void dfsHelper(ArrayList<Edge>[] graph,int curr,boolean vis[]){
        System.out.print(curr+" ");
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                dfsHelper(graph,e.dest,vis);
            }
        }
    }
    public static void main(String args[]){
        int v=8;
        ArrayList<Edge>[] graph=new ArrayList[v];
        createGraph(graph);
        dfs(graph);
    }
}