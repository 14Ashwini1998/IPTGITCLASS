package com.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

public class ReadExcelData {
    //datadriven
    public static String readParticularData(int rowvalue, int columvalue){

        String data = null;
        try{
            File file = new File("C:\\Users\\hp\\Downloads\\DataDriven_IPT.xlsx");
            Workbook book = new XSSFWorkbook(file);
            Sheet sheet = book.getSheet("Sheet1");
            Row row = sheet.getRow(rowvalue);
            Cell cell = row.getCell(columvalue);
            DataFormatter dataFormatter = new DataFormatter();
            data = dataFormatter.formatCellValue(cell);
            System.out.println(data);

        } catch (Exception e) {
            e.printStackTrace();
        }
 return data;

    }


    public static void getAllData(){
        try {
            File file = new File("C:\\Users\\hp\\Downloads\\DataDriven_IPT.xlsx");
            Workbook book = new XSSFWorkbook(file);
            Sheet sheet = book.getSheet("Sheet1");
            int lastrownum =sheet.getLastRowNum();
            System.out.println("no of rows"+lastrownum);
            short lastcolnum = sheet.getRow(0).getLastCellNum();
            System.out.println("no of col"+lastcolnum);
            for (int rownum =1; rownum<=lastrownum; rownum++)
            {
                for(int colnum =0; colnum<=lastcolnum; colnum++)
                {
                    Row row = sheet.getRow(rownum);
                    Cell cell = row.getCell(colnum);
                    DataFormatter dataFormat = new DataFormatter();
                    String data = dataFormat.formatCellValue(cell);
                    System.out.println(data);
                }

            }
            // DataFormatter --> it will convert the cell datatype in to string


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        getAllData();
    }

}
