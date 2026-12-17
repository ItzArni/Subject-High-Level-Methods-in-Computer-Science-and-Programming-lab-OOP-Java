package org.example;

public class Balance {
    private long left;
    private long right;

    public void addLeft(int weight) {
        left += weight;
    }

    public void addRight(int weight) {
        right += weight;
    }

    public void result() {
        if (left == right) {
            System.out.println("=");
        } else if (left > right) {
            System.out.println("L");
        } else {
            System.out.println("R");
        }
    }
}
