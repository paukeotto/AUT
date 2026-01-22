package org.tufrusher.aut.singleton;

import org.tufrusher.aut.storage.TestingMethodParamStorage;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:14
 **/
public class TestingMethodParamStorageSingleton {
    private final static TestingMethodParamStorage INSTANCE = new TestingMethodParamStorage();
    private TestingMethodParamStorageSingleton() {
    }
    public static TestingMethodParamStorage getInstance(){
        return INSTANCE;
    }
}
