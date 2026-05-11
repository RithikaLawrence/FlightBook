package listeners;

import base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            BaseTest test = (BaseTest) result.getInstance();

            if (test.driver != null) {
                File src = ((TakesScreenshot) test.driver).getScreenshotAs(OutputType.FILE);

                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

                File dest = new File("screenshots/" + result.getName() + "_" + timeStamp + ".png");

                FileUtils.copyFile(src, dest);
            }

        } catch (Exception e) {
            System.out.println("Screenshot not captured");
        }
    }
}