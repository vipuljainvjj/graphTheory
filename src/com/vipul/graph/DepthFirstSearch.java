package com.vipul.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DepthFirstSearch {

    // to process graph first build adjacency list
    public static void main(String[] args) {
        String permutation = "abcdef";
        Map<String, List<String>> adjacencyList = new HashMap<>();
        for (int i = 0; i < permutation.length(); i ++) {
            adjacencyList.put(String.valueOf(permutation.charAt(i)), new ArrayList<>());
            for (int j = 0; j < permutation.length(); j ++) {
                if (i != j) {
                    adjacencyList.get(String.valueOf(permutation.charAt(i))).add(String.valueOf(permutation.charAt(j)));
                }
            }
        }
        System.out.println(adjacencyList);






    }

}
