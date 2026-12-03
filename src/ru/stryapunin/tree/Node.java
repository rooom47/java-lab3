package ru.stryapunin.tree;

import java.util.ArrayList;

public class Node {
    // null = значение ещё не задано
    private Integer value;
    private Node parent;
    private Node left;
    private Node right;

    public Node() {
    }

    public Integer getValue() {
        return value;
    }

    // меньше или равно - влево, больше - вправо
    public void add(int newValue) {
        if (value == null) {
            value = newValue;
        } else if (newValue > value) {
            if (right == null) {
                right = new Node();
                right.parent = this;
            }
            right.add(newValue);
        } else {
            if (left == null) {
                left = new Node();
                left.parent = this;
            }
            left.add(newValue);
        }
    }

    public boolean contains(int searchValue) {
        return find(searchValue) != null;
    }

    private Node find(int searchValue) {
        if (value == null) {
            return null;
        }
        if (searchValue == value) {
            return this;
        }
        Node next = (searchValue > value) ? right : left;
        if (next == null) {
            return null;
        }
        return next.find(searchValue);
    }

    public void remove(int removeValue) {
        Node node = find(removeValue);
        if (node != null) {
            node.removeThis();
        }
    }

    // удаляем узел: у него может быть 0, 1 или 2 потомка
    private void removeThis() {
        if (left != null && right != null) {
            // два потомка: ставим сюда максимум из левой части
            Node max = left;
            while (max.right != null) {
                max = max.right;
            }
            value = max.value;
            max.removeThis();
        } else if (left != null || right != null) {
            Node child = (left != null) ? left : right;
            replaceWith(child);
        } else {
            if (parent == null) {
                value = null;
            } else if (parent.left == this) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        }
    }

    private void replaceWith(Node child) {
        if (parent == null) {
            value = child.value;
            left = child.left;
            right = child.right;
            if (left != null) left.parent = this;
            if (right != null) right.parent = this;
        } else {
            if (parent.left == this) {
                parent.left = child;
            } else {
                parent.right = child;
            }
            child.parent = parent;
        }
    }

    // обход в глубину: узел, потом левые, потом правые
    private void collect(ArrayList<Integer> list) {
        if (value == null) {
            return;
        }
        list.add(value);
        if (left != null) left.collect(list);
        if (right != null) right.collect(list);
    }

    @Override
    public String toString() {
        ArrayList<Integer> list = new ArrayList<>();
        collect(list);
        return list.toString();
    }
}
