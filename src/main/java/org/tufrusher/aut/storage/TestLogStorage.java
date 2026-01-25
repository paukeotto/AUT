package org.tufrusher.aut.storage;

import lombok.Getter;
import lombok.Setter;
import org.tufrusher.aut.model.bo.TestLog;

import java.util.ArrayList;
import java.util.List;

/**
 * 产生的内存测试日志
 *
 * @author 璃樘鼎臻
 * @since 2026/1/20 23:15
 **/
@Getter
@Setter
public class TestLogStorage {
    private List<TestLog>testLogs=new ArrayList<>();
}
