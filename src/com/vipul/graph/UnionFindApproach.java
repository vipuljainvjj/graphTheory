package com.vipul.graph;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class UnionFindApproach {

    public static void main(String[] args) {
        int n = 5; // vertex
        int c_road = 5;
        int c_lib = 2;

        List<Integer> edge1 = List.of(1,2);
        List<Integer> edge2 = List.of(1,2);
        List<Integer> edge3 = List.of(1,2);
        List<Integer> edge4 = List.of(1,2);

        List<List<Integer>> edges = List.of(edge1, edge2, edge3, edge4);

        calculateUsingAdjacencyList(n, c_lib, c_road, edges);
        calculateUsingUnionFind(n, c_lib, c_road, edges);
    }

    /*
     *
     * The function is expected to return a LONG_INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. INTEGER c_lib
     *  3. INTEGER c_road
     *  4. 2D_INTEGER_ARRAY cities
     *  this approach maintain graph data in adjacencyListMatrix
     *  then iterate over graph to identity logic
     *
     */

    public static long calculateUsingAdjacencyList(int n, int c_lib, int c_road, List<List<Integer>> cities) {
//        System.out.println("Time Taken Start Buiding matrix " + new Date());
        long finalCost = 0;
        int totalRecords = n + 1;

        // if c_road is greater than create library in each city
        if (c_road > c_lib) {
            finalCost = (long) c_lib * n;
            System.out.println(finalCost);
            return finalCost;
        }

        // create the list of connected routes
        List<List<Integer>> matrix = new ArrayList<>();

        // initialize each route
        IntStream.range(0, totalRecords).forEach(i -> {
            matrix.add(new ArrayList<>());
        });

        // populate the connected cities
        cities.forEach(routes -> {
            matrix.get(routes.get(0)).add(routes.get(1));
            matrix.get(routes.get(1)).add(routes.get(0));
        });

        // to maintain visited vertex in a graph
        List<Boolean> marked = Stream.generate(() -> Boolean.FALSE).limit(totalRecords).collect(Collectors.toList());
        marked.set(0, Boolean.TRUE);

//        System.out.println("Time Taken Ending Buiding matrix and start execution " + new Date());

        int counter = 0;
        int nonVisitedVertex = marked.indexOf(Boolean.FALSE);

        while (nonVisitedVertex != -1) {
            marked.set(nonVisitedVertex, Boolean.TRUE);
            int totalEdges = exploringEdges(matrix, marked, nonVisitedVertex);
            finalCost += (long) Math.multiplyFull(totalEdges, c_road);
            nonVisitedVertex = marked.indexOf(Boolean.FALSE);
            counter ++;
        }
        finalCost += (long) Math.multiplyFull(counter, c_lib);
        System.out.println(finalCost);
//        System.out.println("Time Taken Ending execution " + new Date());
        return finalCost;
    }

    public static int exploringEdges(List<List<Integer>> matrix,
                                     List<Boolean> marked, int nonVisitedVertex) {
        LinkedList<Integer> exploringEdges = new LinkedList<>();
        exploringEdges.add(nonVisitedVertex);
        int exploredEdges = 0;

        while (!exploringEdges.isEmpty()) {
            Integer vertex = exploringEdges.poll();

            for (Integer adjacentVertex : matrix.get(vertex)) {
                if (!marked.get(adjacentVertex)) {
                    exploringEdges.add(adjacentVertex);
                    exploredEdges ++;
                    marked.set(adjacentVertex, Boolean.TRUE);
                }
            }

        }
        return exploredEdges;
    }

    public static long calculateUsingUnionFind(int n, int c_lib, int c_road, List<List<Integer>> cities) {
        long finalCost = 0;
        int totalRecords = n + 1;
        int requiredRoad = 0;

        // if c_road is greater than create library in each city
        if (c_road > c_lib) {
            finalCost = (long) c_lib * n;
            System.out.println(finalCost);
            return finalCost;
        }

        List<Integer> parentLinkList = Stream.iterate(0, i ->  i + 1).limit(totalRecords).collect(toList());

        for (List<Integer> city : cities) {
            int p = find(parentLinkList, city.get(0));
            int q = find(parentLinkList, city.get(1));
            if (p != q) {
                requiredRoad ++;
                parentLinkList.set(q, p);
            }
        }
        finalCost += (long) Math.multiplyFull(requiredRoad, c_road);

        // update root node for each vertex, so that we can identify total graphs
        for (int i = 1; i < parentLinkList.size(); i ++)  {
            int parent = find(parentLinkList, i);
            parentLinkList.set(i, parent);
        }
        parentLinkList.remove(0);
        Set<Integer> totalLibraries = new HashSet<>(parentLinkList);

        finalCost += (long) Math.multiplyFull(totalLibraries.size(), c_lib);
        System.out.println(finalCost);
        return finalCost;
    }

    /**
     *
     * @param parentLinkList
     * @param p
     * @return
     * this method recursively find vertex where it is pointing to itself or root node
     * In each iteration we search for vertex which is pointed by current vertex
     *
     */
    public static int find(List<Integer> parentLinkList, int p) {
        int parent = parentLinkList.get(p);
        /*while (parent != p) {
            p = parent;
            parent = parentLinkList.get(p);
        }*/
        if (parent == p) {
            return p;
        } else {
            return find(parentLinkList, parent);
        }
    }
}

/*
Sun Nov 03 20:01:39 IST 2024
5948772399
7902963560
1739991079
Sun Nov 03 20:01:58 IST 2024
 */