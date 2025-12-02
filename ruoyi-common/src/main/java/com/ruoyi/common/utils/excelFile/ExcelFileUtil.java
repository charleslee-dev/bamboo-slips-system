package com.ruoyi.common.utils.excelFile;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ExcelFileUtil {

    public static ExcelData getExcelData(String fileUrl) throws IOException {
        // 读取文件
        URL url = new URL(fileUrl);
        //打开链接
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(10 * 1000);
        InputStream inputStream = conn.getInputStream();
        // 读取数据
        XSSFWorkbook sheets = new XSSFWorkbook(inputStream);
        XSSFSheet sheet = sheets.getSheetAt(0);
        int rows = sheet.getPhysicalNumberOfRows();
        ExcelData excelData = new ExcelData();
        excelData.setSheet(sheet);
        excelData.setRows(rows);
        return excelData;
    }

}
