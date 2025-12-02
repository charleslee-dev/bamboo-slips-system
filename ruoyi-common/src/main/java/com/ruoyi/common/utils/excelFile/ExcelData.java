package com.ruoyi.common.utils.excelFile;

import org.apache.poi.xssf.usermodel.XSSFSheet;

public class ExcelData {

    private XSSFSheet sheet;

    private int rows;

    public XSSFSheet getSheet() {
        return sheet;
    }

    public void setSheet(XSSFSheet sheet) {
        this.sheet = sheet;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }
}
