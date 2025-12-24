package org.tufrusher.aut.singleton;

import org.tufrusher.aut.storage.AutoUnitTestStorage;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/23 15:42
 **/
public class AutoUnitTestStorageSingleton {
    private static final AutoUnitTestStorage INSTANCE = new AutoUnitTestStorage();
    private AutoUnitTestStorageSingleton() {
    }
    public static AutoUnitTestStorage getInstance(){
        return INSTANCE;
    }
}
