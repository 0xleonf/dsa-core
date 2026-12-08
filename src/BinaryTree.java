package com.dsa;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class BinaryTree<T> {
    private Node<T> root;

    public static class Node<T> {
        T value;
        Node<T> left;
        Node<T> right;

        public Node(T value) { this.value = value; }
        public Node(T value, Node<T> left, Node<T> right) {
            this.value = value; this.left = left; this.right = right;
        }

        public T getValue() { return value; }
        public Node<T> getLeft() { return left; }
        public Node<T> getRight() { return right; }
        public void setLeft(Node<T> left) { this.left = left; }
        public void setRight(Node<T> right) { this.right = right; }
    }

    public BinaryTree() {}
    public BinaryTree(T rootValue) { this.root = new Node<>(rootValue); }
    public BinaryTree(Node<T> root) { this.root = root; }

    public Node<T> getRoot() { return root; }
    public void setRoot(Node<T> root) { this.root = root; }
    public boolean isEmpty() { return root == null; }

    public void insertLeft(Node<T> parent, T value) {
        if (parent == null) throw new IllegalArgumentException("Parent cannot be null");
        parent.left = new Node<>(value);
    }

    public void insertRight(Node<T> parent, T value) {
        if (parent == null) throw new IllegalArgumentException("Parent cannot be null");
        parent.right = new Node<>(value);
    }

    public List<T> dfsPreOrder() {
        List<T> result = new ArrayList<>();
        dfsPreOrder(root, result);
        return result;
    }
    private void dfsPreOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        result.add(node.value);
        dfsPreOrder(node.left, result);
        dfsPreOrder(node.right, result);
    }

    public List<T> dfsInOrder() {
        List<T> result = new ArrayList<>();
        dfsInOrder(root, result);
        return result;
    }
    private void dfsInOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        dfsInOrder(node.left, result);
        result.add(node.value);
        dfsInOrder(node.right, result);
    }

    public List<T> dfsPostOrder() {
        List<T> result = new ArrayList<>();
        dfsPostOrder(root, result);
        return result;
    }
    private void dfsPostOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        dfsPostOrder(node.left, result);
        dfsPostOrder(node.right, result);
        result.add(node.value);
    }

    public List<T> bfs() {
        List<T> result = new ArrayList<>();
        if (root == null) return result;
        java.util.Queue<Node<T>> queue = new java.util.LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> node = queue.poll();
            result.add(node.value);
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
        return result;
    }

    public void forEachPreOrder(Consumer<T> action) { forEachPreOrder(root, action); }
    private void forEachPreOrder(Node<T> node, Consumer<T> action) {
        if (node == null) return;
        action.accept(node.value);
        forEachPreOrder(node.left, action);
        forEachPreOrder(node.right, action);
    }

    public int height() { return height(root); }
    private int height(Node<T> node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int size() { return size(root); }
    private int size(Node<T> node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    @Override public String toString() {
        if (root == null) return "Empty";
        StringBuilder sb = new StringBuilder();
        toString(root, "", true, sb);
        return sb.toString();
    }
    private void toString(Node<T> node, String prefix, boolean isLast, StringBuilder sb) {
        if (node == null) return;
        sb.append(prefix).append(isLast ? "└── " : "├── ").append(node.value).append("\n");
        if (node.left != null || node.right != null) {
            if (node.left != null) toString(node.left, prefix + (isLast ? "    " : "│   "), node.right == null, sb);
            if (node.right != null) toString(node.right, prefix + (isLast ? "    " : "│   "), true, sb);
        }
    }
}