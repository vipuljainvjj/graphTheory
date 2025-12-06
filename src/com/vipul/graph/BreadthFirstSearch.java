package com.vipul.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BreadthFirstSearch {

    public static void main(String[] args) {
        int n = 5; // vertex
        int m = 4; // edge

        List<Integer> edge1 = List.of(1,2);
        List<Integer> edge2 = List.of(1,2);
        List<Integer> edge3 = List.of(1,2);
        List<Integer> edge4 = List.of(1,2);

        List<List<Integer>> edges = List.of(edge1, edge2, edge3, edge4);

        int s = 1; // starting point

        bfs(n, m, edges, s);
    }
    /*
     * Complete the 'bfs' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. INTEGER m
     *  3. 2D_INTEGER_ARRAY edges
     *  4. INTEGER s
     */

    /*
        Consider an undirected graph where each edge weighs 6 units.
        Each of the nodes is labeled consecutively from 1 to n.

        You will be given a number of queries.
        For each query, you will be given a list of edges describing an undirected graph.
        After you create a representation of the graph, you must determine and report the shortest distance to each
        of the other nodes from a given starting position using the breadth-first search algorithm (BFS).
        Return an array of distances from the start node in node number order. If a node is unreachable, return -1 for that node.
     */

    public static List<Integer> bfs(int n, int m, List<List<Integer>> edges, int s) {
        // Adding one as array is zero index whereas here we are taken one as starting point
        int totalNodes = n + 1;
        List<Integer> shortestPath = new ArrayList<>();

        // Queue to maintain intermediate visited node
        LinkedList<Integer> exploringPath = new LinkedList<>();

        // this list maintain from indexed node whether we can go
        List<Integer> pathTo = Stream.generate(() -> -1).limit(totalNodes).collect(Collectors.toList());

        // Arraylist to check whether the node has visited or not
        List<Boolean> marked = Stream.generate(() -> Boolean.FALSE).limit(totalNodes).collect(Collectors.toList());

        // adjacency matrix
        List<List<Integer>> matrix = new ArrayList<>();

        // Initialize the matrix - have empty path for each node
        IntStream.range(0, totalNodes).forEach(i -> {
            matrix.add(new ArrayList<>());
        });

        // based on the provided edges build the path for each vertex
        edges.forEach(edge -> {
            matrix.get(edge.get(0)).add(edge.get(1));
            matrix.get(edge.get(1)).add(edge.get(0));
        });

        // start from starting point
        exploringPath.add(s);
        marked.set(s, Boolean.TRUE);

        while (!exploringPath.isEmpty()) {

            Integer vertex = exploringPath.poll();
            for (Integer adjacentVertex : matrix.get(vertex)) {

                if (!marked.get(adjacentVertex)) {
                    exploringPath.add(adjacentVertex);
                    // creating this list
                    pathTo.set(adjacentVertex, vertex);
                    marked.set(adjacentVertex, Boolean.TRUE);
                }
            }
        }

        for (int i = 1; i < totalNodes; i ++) {
            if (i == s) {
                continue;
            }
            if (marked.get(i)) {
                int connection = pathTo.get(i);
                int path = 6;
                while (connection != s) {
                    connection = pathTo.get(connection);
                    path += 6;
                }
                shortestPath.add(path);
            } else {
                shortestPath.add(-1);
            }
        }
        return shortestPath;
    }

}