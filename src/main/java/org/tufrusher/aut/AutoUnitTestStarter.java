package org.tufrusher.aut;

import lombok.Getter;
import org.tufrusher.aut.processor.AutoUnitTestProcessor;
import org.tufrusher.aut.singleton.AutoUnitTestProcessorSingleton;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/22 16:44
 * 自动测试启动器
 **/
public class AutoUnitTestStarter {

    private final AutoUnitTestProcessor processor= AutoUnitTestProcessorSingleton.getInstance();

    /**
     * 基本配置路径
     */
    private final String path;
    public static TestBuilder builder(){
        return new TestBuilder();
    }
    public AutoUnitTestStarter(TestBuilder builder){
        this.path = builder.path;
    }

    /**
     * 自动测试入口
     */
    public void start(){
        processor.start(path);
    }

    @Getter
    public static class TestBuilder{
        private String path;
        public TestBuilder path(String path){
            this.path = path;
            return this;
        }

        public AutoUnitTestStarter build(){
            return new AutoUnitTestStarter(this);
        }
    }
}
