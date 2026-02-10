package org.tufrusher.aut.tool;

import com.alibaba.fastjson.JSON;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.model.config.clazz.ExampleConfig;
import java.util.List;

/**
 * 负责组合测试用例助理的提示词
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 19:59
 **/
public class TestCaseProducePromptProducer {

    public static String processLowPowerRequest(String methodDescription, List<String>paramsDescription, String resultDescription, List<ExampleConfig> exampleConfigs){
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
        result.append("理解方法的需求,尝试用json表示参数和返回值");
        return result.toString();
    }

    public static String processLowPowerCase(Integer paramNum){
        StringBuilder temp= new StringBuilder();
        temp.append("____,".repeat(Math.max(0, paramNum)));
        if(paramNum>0){
            temp.deleteCharAt(temp.length()-1);
        }
        return """
                {"params": [
                """+temp+
                """
                ], "exception": null, "result": ____, "analyzeMode": null}
                填空，不许修改原来的格式.
                "params"后填合适的参数测试用例，"result"后填该用例经过方法的返回值
                填入的值和之前提到的参数和返回值类型一致
                你的回答应该只有这个json，不许包含别的提示词
                """;
    }
    public static String processValid(String methodDescription, List<String>paramsDescription, String resultDescription, List<ExampleConfig> exampleConfigs, Integer num, Integer tValue) {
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


    public static String processInvalidException() {
        return """
                在原有要求上继续生成无效等价域的测试用例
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
                exception代表该用例会抛出什么异常的json,这个json应该带有@type:全限定名标注何种异常,如果没有，就是null,这里你测试的是无效等价域，一定会抛出RuntimeException或其子类，你根据方法描述判断，如果没写提示，你直接认为exception的值就是一个RuntimeException对象的json。
                result 是null
                analyzeMode代表你使用的上述四种黑盒分析法其一
                如果你认为没有无效区域，可以返回一个空列表，但是必须保证json格式
                """;
    }

    public static String processInvalidNull() {
        return """
                在原有要求上继续生成无效等价域的测试用例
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
                exception代表该用例会抛出什么异常的json,这个json应该带有@type:全限定名标注何种异常,如果没有，就是null,这里你测试的是无效等价域，一定以null作为结果返回
                result 是null
                analyzeMode代表你使用的上述四种黑盒分析法其一
                如果你认为没有无效区域或者返回值是一个基本类型（基本类型无法以null作为返回值），可以返回一个空列表，但是必须保证json格式
                """;
    }


    public static String processFeedback(List<TestLog>failTestLogs) {
        return """
                这是你之前生成测试用例的断言失败集
                结合之前对方法的描述，针对每个测试用例你需要:
                将TestLog的assertResult字段在"false"前加上一个百分数代表准确性。例如：如果你认为自己的测试需求理解无误或者计算无误那就是"100%false"，如果你认为自己的测试需求的确理解有误那就是"0%false"
                修改完的结果应该是一个List<String>按顺序储存你的输出，你的回答应该只有一个json能反序列化为List<String>对象
                以下是失败集:
                """+ JSON.toJSONString(failTestLogs);
    }
}
