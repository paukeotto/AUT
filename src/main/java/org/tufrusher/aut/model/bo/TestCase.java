package org.tufrusher.aut.model.bo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 测试用例对象
 *
 * @author 璃樘鼎臻
 * @since 2026/1/24 14:14
 **/
@Data
public class TestCase {
    private List<Object>params = new ArrayList<>();
    private Object result = null;
    private Exception exception = null;
    private String analyzeMode = null;
}
