package TestingUsingApachiPackage;

public class ApacheTestForLoop {
	package TestingUsingApachiPackage;

	import java.io.File;
	import java.io.FileInputStream;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	    public static void main(String args[]) throws Exception {

	        File src = new File("C:\\SeleniumJavaPrograms\\ApacheFolder\\Values.xlsx");
	        FileInputStream fis = new FileInputStream(src);

	        XSSFWorkbook eb = new XSSFWorkbook(fis);
	        XSSFSheet sheet1 = eb.getSheetAt(0);

	        String data0 = sheet1.getRow(0).getCell(0).getStringCellValue();
	        System.out.println("Data Excel is " + data0);

	        String data1 = sheet1.getRow(0).getCell(1).getStringCellValue();
	        System.out.println("Data Excel is " + data1);

	        eb.close(); // good practice
	    }
	}
}
