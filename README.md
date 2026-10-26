# AutoUnitTester

基于大模型的黑盒无状态自动化单元测试框架。

## 概述

传统自动测试以代码覆盖率、可执行性为指标，难以验证“需求是否真正实现”。本框架以测试需求为唯一输入，与被测源码保持隔离，自动完成需求理解、用例生成、方法调用、断言与报告。适用范围为输出仅由入参决定的 Java 无状态方法。

## 工作方式

读取 `config.yml`，按 `enabledFile` 加载类配置 XML（需求描述、参数与返回类型），将需求连同 RAG 检索到的黑盒理论交给大模型生成结构化用例；再反射创建被测对象、调用方法，用通用断言递归比较返回值；可选无效等价域测试与失败用例反馈，最后按类输出 `.log`。

## 运行方式

1. 配置 `llm.apiKey`、`aut.testFolder`、`aut.outputPath`、`aut.enabledFile`；
2. 运行 `org.tufrusher.Main`，或 `mvn compile exec:java -Dexec.mainClass=org.tufrusher.Main`；
3. 也可作为依赖引入，调用 `AutoUnitTestStarter.builder().path("config.yml").build().start()`；
4. 日志输出至 `outputPath`（默认当前目录），以类全限定名命名。
