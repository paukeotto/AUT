package org.tufrusher.aut.tool;

import org.tufrusher.aut.model.config.clazz.ExampleConfig;

import java.util.List;

/**
 * 负责组合测试用例助理的提示词
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 19:59
 **/
public class TestCaseProducePromptProducer {
    public static String process(String methodDescription, List<String>paramsDescription,String resultDescription, List<ExampleConfig> exampleConfigs,Integer num,Integer tValue) {
        StringBuilder result= new StringBuilder("方法描述为:" + methodDescription + '\n');
        for (int i = 0; i < paramsDescription.size(); i++) {
            result.append("第")
                    .append(i+1)
                    .append("个参数含义为:")
                    .append(paramsDescription.get(i))
                    .append('\n');
        }
        result.append("返回值含义为")
                .append(resultDescription)
                .append('\n');

        if(exampleConfigs!=null&&!exampleConfigs.isEmpty()) {
            result.append("有如下示例:\n");
            for (int i = 0; i < exampleConfigs.size(); i++) {
                result.append("第")
                        .append(i+1)
                        .append("示例:")
                        .append("参数表")
                        .append(exampleConfigs.get(i).getParamValue())
                        .append("得到")
                        .append(exampleConfigs.get(i).getResultValue())
                        .append('\n');
            }
        }
        result.append("""
                你的回答还应该包含你使用何种黑盒分析法:
                • Equivalence Partitioning
                • Boundary Value Analysis
                • Decision Table Testing
                • State Transition Testing
                我会将你的结果反序列化为这个类的列表,也就是List<AssistantFeedBack>:
                public class AssistantFeedBack {
                    private List<String>params = new ArrayList<>();
                    private String exception;
                    private String result;
                    private String analyzeMode;
                }
                params代表生成用例的参数表对象json,不允许改变原来参数的顺序
                exception代表该用例会抛出什么异常的json,这个json应该带有@type:全限定名标注何种异常,如果没有，就是null
                result代表生成用例的返回值对象json，如果没有，就是null
                analyzeMode代表你使用的上述四种黑盒分析法其一
                确保我能这样反序列化你的json回答。
                """);
        result.append("你应该至少生成")
                .append(num)
                .append("个测试用例，")
                .append("并且按照t维覆盖法进行测试用例产生，取t值为")
                .append(tValue)
                .append('\n');
        result.append("你专注于有效等价域\n");

        return result.toString();
    }
}
