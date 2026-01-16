package org.tufrusher.aut.storage;

import lombok.Getter;
import lombok.Setter;
import org.tufrusher.aut.model.config.clazz.XmlClassConfig;

/**
 * 保存一份当前处理的类配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 13:20
 **/
@Getter
@Setter
public class XmlClassStorage {
    private XmlClassConfig xmlClassConfig;
}
