package org.tufrusher;

import org.tufrusher.aut.AutoUnitTestStarter;

/**
 * @author TUFRusher
 */
public class Main {
    public static void main(String[] args) {
        AutoUnitTestStarter autoUnitTestStarter=AutoUnitTestStarter
                .builder()
                .path("config.yml")
                .build();
        autoUnitTestStarter.start();
    }
}