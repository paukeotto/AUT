package org.tufrusher.aut.processor;

import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.tufrusher.aut.model.config.clazz.XmlClassConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.singleton.XmlClassStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.storage.XmlClassStorage;
import org.tufrusher.aut.tool.XmlClassConfigReader;
import java.util.ArrayList;
import java.util.List;

/**
 * 负责切换当前处理的类配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 16:16
 **/
@Slf4j
public class AutoUnitTestClassConfigProcessor {
    private final AutoUnitTestStorage globalStorage= AutoUnitTestStorageSingleton.getInstance();
    private final XmlClassStorage xmlClassStorage= XmlClassStorageSingleton.getInstance();
    private final List<String> paths=new ArrayList<>();
    private int iterator=0;
    /**
     * 导入全局配置指定路径的所有文件路径
     */
    public void init(){
        paths.clear();
        iterator=0;
        String folderPath=globalStorage.getBaseConfig().getAut().getTestFolder();
        String enabledFile=globalStorage.getBaseConfig().getAut().getEnabledFile();
        if(enabledFile==null){
            return;
        }
        String[] enabledFiles=enabledFile.split(";");
        //noinspection AlibabaUndefineMagicConstant
        if(folderPath.charAt(folderPath.length()-1)!='/'&&folderPath.charAt(folderPath.length()-1)!='\\'){
            folderPath=folderPath+'/';
            folderPath=folderPath.replace('\\','/');
        }
        for(String path:enabledFiles){
            paths.add(folderPath+path);
        }
    }

    /**
     * 切换到下一个类测试配置
     * @return 如果已经全部测试完成，返回false，否则返回true
     */
    public boolean nextClassConfig() throws DocumentException {
        if(iterator==paths.size()){
            return false;
        }else{
            XmlClassConfig xmlClassConfig=XmlClassConfigReader.readClassConfigByPath(paths.get(iterator));
            xmlClassStorage.setXmlClassConfig(xmlClassConfig);
            iterator++;
            return true;
        }
    }
}
