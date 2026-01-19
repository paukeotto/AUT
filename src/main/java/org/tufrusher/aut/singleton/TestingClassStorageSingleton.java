package org.tufrusher.aut.singleton;

import org.tufrusher.aut.storage.TestingClassStorage;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/17 17:06
 **/
public class TestingClassStorageSingleton {
    private final static TestingClassStorage INSTANCE = new TestingClassStorage();
    private  TestingClassStorageSingleton() {
    }
    public static TestingClassStorage getInstance(){
        return INSTANCE;
    }
}
