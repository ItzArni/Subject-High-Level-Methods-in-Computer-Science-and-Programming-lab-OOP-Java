package org.example;

public class Bell {
    private boolean ding = true;

    public void sound() {
        System.out.println(ding ? "ding" : "dong");
        ding = !ding;
    }
}
