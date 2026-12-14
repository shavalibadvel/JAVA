import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import javax.print.DocFlavor;
import java.net.MalformedURLException;
import java.net.URL;

public class AppTest {

    static AppiumDriver driver;
    static void main() throws MalformedURLException {
        openMobileApp();

    }
    public static void openMobileApp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Android");
        caps.setCapability("platformVersion", "16.0");
        caps.setCapability("deviceOrientation", "portrait");
        caps.setCapability("appPackage", "com.example");
        caps.setCapability("appActivity", "com.example.ui.MainActivity");
        caps.setCapability("automationName", "Appium Testing on the Android device");
        URL url=new URL("http://127.0.0.1:4723/");
        driver=new AppiumDriver(url,caps);
        System.out.println("Opening Mobile App and starting app");
    }
}
