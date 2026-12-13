package com.example.pojecgittkachenkova;

public class FefTest {

    public static boolean check() {
        Fef fef = new Fef();
        fef.increase();
        return fef.getCounter() == 1;
    }
}
