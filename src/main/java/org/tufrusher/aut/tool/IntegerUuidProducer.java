package org.tufrusher.aut.tool;

import java.util.UUID;

/**
 * 产生整数uuid
 *
 * @author 璃樘鼎臻
 * @since 2026/1/31 17:33
 **/
public class IntegerUuidProducer {
    public static Integer uuid(){
        return UUID.randomUUID().hashCode()&0x7fffffff;
    }
}
