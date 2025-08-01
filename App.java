package com.jmillony.wo;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Work Orders API — starter");
        // Optionally initialize DB
        Db db = new Db();
        db.initWithSchema();
        System.out.println("DB initialized. You're good to go.");
    }
}
