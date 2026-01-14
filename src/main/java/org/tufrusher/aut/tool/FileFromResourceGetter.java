package org.tufrusher.aut.tool;

import java.io.InputStream;

/**
 * 获取位于资源路径下的文件
 *
 * @author 璃樘鼎臻
 * @since 2026/1/14 14:58
 **/
public class FileFromResourceGetter {
    public static InputStream getByPath(String path){
        return FileFromResourceGetter.class
                .getClassLoader()
                .getResourceAsStream(path);
    }
}
