package registerutest.org.utils;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReporteEjecucion {

    public static String screenshot(WebDriver driver, String nombreScreenshot) throws IOException {
        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshot/" + nombreScreenshot + ".png";
        FileUtils.copyFile(screenshotFile, new File(screenshotPath));
        System.out.println("La captura se guarda en " + screenshotPath);
        return screenshotPath;
    }

    public static void reportePDF(String imagenPath, String nombrePDF) throws IOException, DocumentException {
        String pdfDirectory = "reportes";
        File directory = new File(pdfDirectory);
        if(!directory.exists()){
            directory.mkdirs();
        }
        String fullPdfPath = pdfDirectory + File.separator + nombrePDF;

        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream(fullPdfPath));
            document.open();
            Image screenshot = Image.getInstance(imagenPath);
            screenshot.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), document.getPageSize().getHeight() - document.topMargin() - document.bottomMargin());
            document.add(screenshot);
            System.out.println("Reporte PDF generado con éxito " + nombrePDF);
        }finally {
            if (document.isOpen()){
                document.close();
            }
        }
    }
}
