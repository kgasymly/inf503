package ru.itis.inf503.lab2_3_1;

import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.add(new Node("d"), new Node[0]);
        graph.add(new Node("a"), new Node("d"),new Node("c"));

        while (!graph.isEmpty()) {
            Set<Node> empty = graph.findEmpty();
            graph.removeEmptyNodes(empty);

        }

    }
}
