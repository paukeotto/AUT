package org.tufrusher.aut.model.bo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 助理返回测试用例可直接反序列化的对象
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 20:12
 **/
@Data
public class AssistantFeedBack {
    private List<String>params = new ArrayList<>();
    private String exception;
    private String result;
    private String analyzeMode;
}
