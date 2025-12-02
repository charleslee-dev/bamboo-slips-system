package com.ruoyi.common.utils;

import org.springframework.util.ClassUtils;

import java.io.File;
import java.util.Objects;

public class PathUtils {

    /**
     * 获取服务器存放文件的目录路径
     * @return 目录路径（String)
     */
    public static String getFileDir(String baseUrl){
        String path= baseUrl + "/" + DateUtils.filePathDateNow();
        File dir=new File(path);
        if(!dir.exists()){
            boolean mkdirs = dir.mkdirs();
        }
        return path;
    }

}
