package org.tufrusher.aut.storage;

import lombok.Getter;
import lombok.Setter;
import org.tufrusher.aut.model.config.clazz.MethodConfig;

/**
 * 存储现在测试方法的参数
 *
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:08
 **/
@Getter
@Setter
public class TestingMethodParamStorage {
    private MethodConfig methodConfig;
}
