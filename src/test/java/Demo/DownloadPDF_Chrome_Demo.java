package Demo;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DownloadPDF_Chrome_Demo {
	public static void main(String[] args) throws InterruptedException {
		String downloadFilepath = System.getProperty("user.dir")
				+ File.separator + "downloads";
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadFilepath);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/upload-download");
		WebElement downloadLink = driver.findElement(
				By.id("downloadButton"));
		downloadLink.click();
		Thread.sleep(5000);
		File downloadFile = new File(
			downloadFilepath + "/Free_Test_Data_100KB_PDF.pdf");
		if (downloadFile.exists()) {
			System.out.println("File is downloaded!");
		} else {
			System.out.println("File is not downloaded.");
		}

		driver.quit();
	}
}