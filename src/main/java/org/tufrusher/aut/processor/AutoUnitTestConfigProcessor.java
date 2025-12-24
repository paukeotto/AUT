package org.tufrusher.aut.processor;

import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.model.config.BaseConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/**
 * 负责导入全局配置
 *
 * @author 璃樘鼎臻
 * @since 2025/12/23 02:23
 **/
public class AutoUnitTestConfigProcessor {
    private final AutoUnitTestStorage autoUnitTestStorage = AutoUnitTestStorageSingleton.getInstance();

    public void importGlobalConfig(String path) throws IOException {
        Yaml yaml = new Yaml(new Constructor(BaseConfig.class,new LoaderOptions()));
        InputStream inputStream=this
                .getClass()
                        .getClassLoader()
                                .getResourceAsStream(path);
        BaseConfig baseConfig=yaml.load(inputStream);
        autoUnitTestStorage.setBaseConfig(Objects.requireNonNullElseGet(baseConfig, BaseConfig::new));
    }
}
