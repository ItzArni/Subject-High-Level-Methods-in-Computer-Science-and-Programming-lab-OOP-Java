package org.example;

import exceptions.InvalidDimensionException;
import exceptions.InvalidHeightException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Кнопка");
        Button button = new Button();
        button.click();
        button.click();
        button.click();

        System.out.println("2. Весы");
        Balance balance = new Balance();
        balance.addLeft(5);
        balance.result();
        balance.addRight(8);
        balance.result();
        balance.addLeft(3);
        balance.result();

        System.out.println("3. Звонок");
        Bell bell = new Bell();
        for (int i = 0; i < 4; i++) {
            bell.sound();
        }

        System.out.println("4. Чётные и нечётные числа");
        OddEvenSeparator numbers = new OddEvenSeparator();
        for (int n : new int[]{7, 4, -3, 0, 4, 9, -2}) {
            numbers.addNumber(n);
        }
        numbers.even();
        numbers.odd();

        System.out.println("5. Таблица");
        Table table = new Table(2, 3);
        table.setValue(0, 0, 6);
        table.setValue(0, 2, -2);
        table.setValue(1, 1, 5);
        System.out.println("Размер " + table.rows() + " x " + table.cols());
        System.out.println(table);
        System.out.println("Ячейка (1, 1) = " + table.getValue(1, 1));
        System.out.println("Среднее = " + table.average());

        System.out.println("6. Фигуры и цилиндры высотой 5");
        Figure[] bases = {new Circle(3), new Rectangle(3, 4)};
        for (Figure base : bases) {
            Cylinder cylinder = new Cylinder(base, 5);
            System.out.println(base);
            System.out.printf("Площадь %.3f, периметр %.3f, объём %.3f%n",
                    base.area(), base.perimeter(), cylinder.volume());
        }

        try {
            new Circle(-1);
        } catch (InvalidDimensionException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Cylinder(bases[0], 0);
        } catch (InvalidHeightException e) {
            System.out.println(e.getMessage());
        }
    }
}
