package org.tufrusher.aut.storage;

import lombok.Getter;
import org.tufrusher.aut.tool.IntegerUuidProducer;

/**
 * 对话id存储器
 *
 * @author 璃樘鼎臻
 * @since 2026/2/3 16:52
 **/

public class DialogIdStorage {

    @Getter
    private static Integer testCaseAssistanceId=0;

    public static void nextTestCaseAssistanceId() {
        testCaseAssistanceId= IntegerUuidProducer.uuid();
    }

}
