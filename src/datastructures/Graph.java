package datastructures;

import java.util.*;

public class Graph {

    private int vertices;

    private LinkedList<Integer>[] adjList;

    String[] stores = {
            "Store A",
            "Store B",
            "Store C",
            "Store D",
            "Store E"
    };

    public Graph(int vertices) {

        this.vertices = vertices;

        adjList = new LinkedList[vertices];

        for(int i = 0; i < vertices; i++) {

            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int source,
                        int destination) {

        adjList[source].add(destination);

        adjList[destination].add(source);
    }

    public void bfs(int start) {

        boolean[] visited =
                new boolean[vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        System.out.print(
                "BFS : ");

        boolean first = true;

        while(!queue.isEmpty()) {

            int current =
                    queue.poll();

            if(!first) {

                System.out.print(
                        " -> ");
            }

            System.out.print(
                    stores[current]);

            first = false;

            for(int neighbor :
                    adjList[current]) {

                if(!visited[neighbor]) {

                    visited[neighbor] = true;

                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public void dfs(int start) {

        boolean[] visited =
                new boolean[vertices];

        System.out.print(
                "DFS : ");

        dfsUtil(
                start,
                visited);

        System.out.println();
    }

    private boolean firstDFS = true;

    private void dfsUtil(
            int vertex,
            boolean[] visited) {

        visited[vertex] = true;

        if(!firstDFS) {

            System.out.print(
                    " -> ");
        }

        System.out.print(
                stores[vertex]);

        firstDFS = false;

        for(int neighbor :
                adjList[vertex]) {

            if(!visited[neighbor]) {

                dfsUtil(
                        neighbor,
                        visited);
            }
        }
    }
}