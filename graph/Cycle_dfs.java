import java.util.*;
public class Cycle_dfs{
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
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,5));
        graph[1].add(new Edge(1,0,5));
        graph[1].add(new Edge(1,2,1));
        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,8));
        graph[3].add(new Edge(3,2,8));
        graph[3].add(new Edge(3,4,2));
        graph[4].add(new Edge(4,3,2));

    }
    public static boolean cycledetection(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(cycledetectionhelper(graph,i,vis,-1)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean cycledetectionhelper(ArrayList<Edge>[] graph,int curr,boolean[] vis,int par){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.des]){
                if(cycledetectionhelper(graph,e.des,vis,curr)){
                    return true;
                }
            }else if(vis[e.des] && e.des!=par){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int V=5;
        ArrayList<Edge>[] graph=new ArrayList[V];
        createGraph(graph);
        System.out.println(cycledetection(graph));

    }
}