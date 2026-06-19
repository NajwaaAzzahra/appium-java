package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import io.cucumber.java.en.*;

import static org.junit.Assert.assertTrue;

public class DashboardSteps {

    WebDriver driver;
    String baseUrl = "https://ptpnfarm.kotadigital.id";
    String jwtToken;

    @Given("Pengguna memiliki token JWT yang valid")
    public void pengguna_memiliki_token_jwt_yang_valid() {
        jwtToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhZmRlbGluZ0lkIjpudWxsLCJjb21tb2RpdHlJZCI6bnVsbCwiZXhwIjoxNzY2MzA3NTAzLCJpYXQiOjE3NTMzNDc1MDMsImtlYnVuSWQiOm51bGwsInBlcnNvbklkIjpudWxsLCJyZWdpb25hbElkIjpudWxsLCJyb2xlSWQiOiJIQTAxIiwidXNlcklkIjoiZjliYjhkMjYtMmZlMS00N2QwLWEyODctNmE2ZTIwMWVhYTIzIn0.KHozdJvcMt_5Z_uNo5Px6epu0TlXTAZQT3bQHzLGBfg"; // ganti token ini dengan token JWT yang valid
    }

    @Given("Pengguna membuka domain utama")
    public void pengguna_membuka_domain_utama() {
        System.setProperty("webdriver.chrome.driver", "kotadigital/src/main/resources/chromedriver.exe"); 
        driver = new ChromeDriver();
        driver.get(baseUrl);
    }

    @When("Pengguna menginpukan token ke local storage")
    public void pengguna_menginpuskan_token_ke_local_storage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.localStorage.setItem('token', arguments[0]);", jwtToken);
    }

    @When("Pengguna masuk halaman dashboard")
    public void pengguna_masuk_halaman_dashboard() {
        driver.get(baseUrl + "/dashboard");
    }

    // @Then("Halaman dashboard berhasil ditampilkan")
    // public void halaman_dashboard_berhasil_ditampilkan() {
    //     // Verifikasi sederhana, misal ada elemen unik dari dashboard
    //     boolean isDashboardVisible = driver.getCurrentUrl().contains("/dashboard");
    //     assertTrue("Dashboard tidak berhasil ditampilkan", isDashboardVisible);

    //     // Atau jika ada elemen spesifik
    //     // assertTrue(driver.findElement(By.id("dashboard-element-id")).isDisplayed());
    // }
    @Then("Halaman dashboard berhasil ditampilkan")
public void halaman_dashboard_berhasil_ditampilkan() {
    // Tunggu sampai elemen dashboard muncul
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement dashboardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//*[@id=\"__nuxt\"]/div[2]/div/div/nav[2]/div/div[2]/div[1]/a/div[2]/div")
    ));

    // Pastikan elemen tampil
    assertTrue("Elemen dashboard tidak ditemukan", dashboardElement.isDisplayed());
}

}
