import java.util.*;
public class haspath{
    public static class Edge{
        int src;
        int des;
        int wt;

        Edge(int s,int d,int w){
            this.src=s;
            this.des=d;
            this.wt=w;
        }
    }
    public static void createGraph(ArrayList<Edge> [] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,5));
        graph[1].add(new Edge(1,2,1));
        graph[2].add(new Edge(2,3,8));
        graph[3].add(new Edge(3,4,2));
        graph[4].add(new Edge(4,0,3));
        graph[2].add(new Edge(2,1,1));
        graph[3].add(new Edge(3,2,8));
    }
    public static boolean haspath(ArrayList<Edge>[] graph,int src,int des,boolean vis[]){
        if(src==des){
            return true;
        }
        vis[src]=true;
        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            if(!vis[e.des] && haspath(graph,e.des,des,vis)){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int V=5;
        ArrayList<Edge>[] graph=new ArrayList[V];
        createGraph(graph);
        System.out.println(haspath(graph,0,3,new boolean[V]));
    }
}