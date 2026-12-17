package org.example;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ObjectsTest {
    private String output(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream data = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(data, true, StandardCharsets.UTF_8)) {
            System.setOut(stream);
            action.run();
        } finally {
            System.setOut(original);
        }
        return data.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    @Test
    void buttonsCountIndependently() {
        Button first = new Button();
        Button second = new Button();
        assertEquals("1\n2\n1\n3\n", output(() -> {
            first.click();
            first.click();
            second.click();
            first.click();
        }));
    }

    @Test
    void weightsAccumulateOnBothSides() {
        Balance scale = new Balance();
        assertEquals("=\nL\nR\n=\n", output(() -> {
            scale.result();
            scale.addLeft(3);
            scale.result();
            scale.addRight(2);
            scale.addRight(4);
            scale.result();
            scale.addLeft(3);
            scale.result();
        }));
    }

    @Test
    void bellsAlternateIndependently() {
        Bell first = new Bell();
        Bell second = new Bell();
        assertEquals("ding\ndong\nding\nding\n", output(() -> {
            first.sound();
            first.sound();
            second.sound();
            first.sound();
        }));
    }

    @Test
    void separatorPreservesOrderAndDuplicates() {
        OddEvenSeparator s = new OddEvenSeparator();
        for (int n : new int[]{7, 4, -3, 0, 4, 9, -2}) {
            s.addNumber(n);
        }
        assertEquals("[4, 0, 4, -2]\n", output(s::even));
        assertEquals("[7, -3, 9]\n", output(s::odd));
    }

    @Test
    void separatorStartsEmpty() {
        OddEvenSeparator s = new OddEvenSeparator();
        assertEquals("[]\n", output(s::odd));
        assertEquals("[]\n", output(s::even));
    }

    @Test
    void newTableContainsZeros() {
        Table t = new Table(2, 3);
        assertEquals(2, t.rows());
        assertEquals(3, t.cols());
        assertEquals(0, t.getValue(1, 2));
        assertEquals(0.0, t.average());
    }

    @Test
    void tableSupportsReplacementAndFractionalAverage() {
        Table t = new Table(2, 2);
        t.setValue(0, 0, -3);
        t.setValue(1, 1, 4);
        t.setValue(1, 1, 5);
        assertEquals(5, t.getValue(1, 1));
        assertEquals("[-3, 0]" + System.lineSeparator() + "[0, 5]", t.toString());
        assertEquals(0.5, t.average());
    }

    @Test
    void sumDoesNotOverflowInt() {
        Table t = new Table(1, 2);
        t.setValue(0, 0, Integer.MAX_VALUE);
        t.setValue(0, 1, Integer.MAX_VALUE);
        assertEquals((double) Integer.MAX_VALUE, t.average());
    }

    @Test
    void emptyTableHasNoAverage() {
        Table t = new Table(0, 3);
        assertEquals(3, t.cols());
        assertThrows(IllegalStateException.class, t::average);
    }
}
