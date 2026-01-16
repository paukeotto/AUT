package org.tufrusher.aut.model.config.base;

import lombok.Data;

import java.sql.Struct;

/**
 * 基本设置
 *
 * @author 璃樘鼎臻
 * @since 2025/12/24 15:17
 **/
@Data
public class AutoUnitTestConfig {
    /**
     * 测试配置文件夹路径
     */
    private String testFolder="";

    /**
     * 启用类xml配置文件，以;分隔
     */
    private String enabledFile;
}
