package com.example.pojecgittkachenkova;

public class Fef {

    private int counter = 0;

    public String getName() {
        return "Fef";
    }

    public int getCounter() {
        return counter;
    }

    public void increase() {
        counter = counter + 1;
    }

    public void reset() {
        counter = 0;
    }

    public String interact() {
        increase();
        return "Fef работает, счётчик = " + counter;
    }
}
