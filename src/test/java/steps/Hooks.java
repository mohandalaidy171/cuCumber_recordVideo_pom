package steps;

import io.cucumber.java.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.DriverManager;
import utils.ExcelUtils;
import utils.VideoRecorder;

import java.time.Duration;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp(Scenario scenario) throws Exception {
        if (Hooks.driver == null) {
            ExcelUtils.loadExcel("src/test/resources/testData.xlsx");
            String URL = ExcelUtils.getValueByKey("configration", "url");

            WebDriverManager.chromedriver().setup();
            Hooks.driver = new ChromeDriver();
            Hooks.driver.get(URL);
            Hooks.driver.manage().window().maximize();
            Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                if (Hooks.driver != null) {
                    Hooks.driver.quit();
                    System.out.println("Driver closed after all scenarios.");
                }
            }));
        }

        VideoRecorder.startRecording(scenario.getName());
    }


    @After
    public void tearDown(Scenario scenario) throws Exception {
        if (VideoRecorder.screenRecorder != null) {
            VideoRecorder.stopRecording();
        }
    }
}
