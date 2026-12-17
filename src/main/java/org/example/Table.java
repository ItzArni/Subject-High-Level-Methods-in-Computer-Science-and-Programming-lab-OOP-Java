package org.example;

import java.util.Arrays;
import java.util.StringJoiner;

public class Table {
    private final int[][] cells;
    private final int columns;

    public Table(int rows, int cols) {
        cells = new int[rows][cols];
        columns = cols;
    }

    public int getValue(int row, int col) {
        return cells[row][col];
    }

    public void setValue(int row, int col, int value) {
        cells[row][col] = value;
    }

    public int rows() {
        return cells.length;
    }

    public int cols() {
        return columns;
    }

    @Override
    public String toString() {
        StringJoiner lines = new StringJoiner(System.lineSeparator());
        for (int[] row : cells) {
            lines.add(Arrays.toString(row));
        }
        return lines.toString();
    }

    public double average() {
        if (rows() == 0 || cols() == 0) {
            throw new IllegalStateException("Таблица пуста");
        }
        long sum = 0;
        for (int[] row : cells) {
            for (int value : row) {
                sum += value;
            }
        }
        return sum / ((double) rows() * cols());
    }
}
