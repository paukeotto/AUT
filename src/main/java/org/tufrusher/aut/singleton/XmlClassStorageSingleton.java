package org.tufrusher.aut.singleton;

import org.tufrusher.aut.storage.XmlClassStorage;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/16 13:21
 **/
public class XmlClassStorageSingleton {
    private final static XmlClassStorage INSTANCE =new XmlClassStorage();
    private XmlClassStorageSingleton() {
    }
    public static XmlClassStorage getInstance() {
        return INSTANCE;
    }
}
