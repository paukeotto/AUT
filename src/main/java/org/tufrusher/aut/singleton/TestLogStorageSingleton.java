package org.tufrusher.aut.singleton;

import org.tufrusher.aut.storage.TestLogStorage;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/22 14:20
 **/
public class TestLogStorageSingleton {
    private final static TestLogStorage INSTANCE = new TestLogStorage();
    private TestLogStorageSingleton(){
    }
    public static TestLogStorage getInstance(){
        return INSTANCE;
    }
}
