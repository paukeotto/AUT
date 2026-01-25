package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.singleton.TestLogStorageSingleton;
import org.tufrusher.aut.singleton.XmlClassStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.storage.TestLogStorage;
import org.tufrusher.aut.storage.XmlClassStorage;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;

/**
 * 存储测试日志至指定地址
 *
 * @author 璃樘鼎臻
 * @since 2026/1/22 14:12
 **/
public class TestLogSaveProcessor {
    private final AutoUnitTestStorage autoUnitTestStorage= AutoUnitTestStorageSingleton.getInstance();
    private final XmlClassStorage xmlClassStorage= XmlClassStorageSingleton.getInstance();
    private final TestLogStorage testLogStorage= TestLogStorageSingleton.getInstance();
    public void saveTestLog() throws IOException {
        String path=autoUnitTestStorage.getBaseConfig().getAut().getOutputPath();
        String className=xmlClassStorage.getXmlClassConfig().getName();
        OutputStream outputStream=new FileOutputStream(path+className.replace('.','-')+".log");
        PrintStream printStream=new PrintStream(outputStream);
        List<TestLog> testLogs=testLogStorage.getTestLogs();
        for(TestLog testLog:testLogs){
            printStream.println("被测类:"+testLog.getClassName());
            printStream.println("被测方法:"+testLog.getMethodName());
            printStream.println("使用参数:"+testLog.getJsonParams().replace('\n','\t'));
            printStream.println("实际返回:"+testLog.getJsonResult().replace('\n','\t'));
            printStream.println("预期返回"+testLog.getJsonAccurateResult().replace('\n','\t'));
            printStream.println("断言结果"+testLog.getAssertResult());
            printStream.println("分析方法"+testLog.getAnalyzeMode());
            printStream.println(testLog.getHasInvalidValue()?"无效等价域":"有效等价域");
            printStream.println(testLog.getHasFeedbackValue()?"反馈结果":"非反馈结果");
            printStream.println("---------------------------------------------------------------------------");
            printStream.println("---------------------------------------------------------------------------");
            printStream.println("---------------------------------------------------------------------------");
        }
        testLogs.clear();
        outputStream.close();
    }
}
