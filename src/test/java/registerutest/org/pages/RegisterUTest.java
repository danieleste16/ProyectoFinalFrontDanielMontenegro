package registerutest.org.pages;

import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterUTest extends PageObject {

    @FindBy(id = "onetrust-accept-btn-handler")
    WebElement cookiesButton;

    @FindBy(css = ".unauthenticated-nav-bar__sign-up")
    WebElement joinNowButton;

    @FindBy(id = "firstName")
    WebElement nombre;

    @FindBy(id = "lastName")
    WebElement apellido;

    @FindBy(id = "email")
    WebElement correo;

    @FindBy(id = "birthMonth")
    WebElement listaMes;

    @FindBy(id = "birthDay")
    WebElement listaDia;

    @FindBy(id = "birthYear")
    WebElement listaAño;

    @FindBy(css = "button.btn.btn-blue[ng-click='validateBasicInfoStep(userForm);']")
    WebElement nextLocationButton;

    @FindBy(css = "button.btn.btn-blue[ng-click='validateAddressInfoStep(forms.userForm);']")
    WebElement nextDevices;

    @FindBy(id = "zip")
    WebElement postalCode;

    @FindBy(id = "countryId")
    WebElement countryList;

    @FindBy(xpath = "//*[@id=\"web-device\"]/div[1]/div[2]/div/div[1]/span")
    WebElement computer;

    @FindBy(xpath = "//span[@aria-label='Select a Version']")
    WebElement version;

    @FindBy(xpath = "//span[@aria-label='Select OS language']")
    WebElement languaje;

    @FindBy(xpath = "//span[@aria-label='Select Brand']")
    WebElement mobile;

    @FindBy(xpath = "//span[@aria-label='Select a Model']")
    WebElement model;

    @FindBy(xpath = "//*[@id=\"mobile-device\"]/div[3]/div[2]/div/div[1]")
    WebElement soMobile;

    @FindBy(css = "button.btn.btn-blue.pull-right[ng-click='validateDevices(userForm);']")
    WebElement NextLastStep;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "confirmPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/form/div[5]/label/span[1]")
    WebElement termOfUse;

    @FindBy(xpath = "//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/form/div[6]/label/span[1]")
    WebElement privacySetting;

    @FindBy(css = "button.btn.btn-blue[ng-click='submitForm(userForm);']")
    WebElement completeSetup;


    WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

    public void openUrlPrueba(String url){
        getDriver().get(url);
        getDriver().manage().window().maximize();
        waitFor(cookiesButton).click();
    }

    public void clicJoinNow(){
        waitFor(joinNowButton).click();
    }

    public void llenarPrimerFormulario(String name, String lastName, String email, String month, String day, String year){
        nombre.sendKeys(name);
        apellido.sendKeys(lastName);
        correo.sendKeys(email);

        Select selectMes = new Select(listaMes);
        selectMes.selectByVisibleText(month);

        Select selectDia = new Select(listaDia);
        selectDia.selectByVisibleText(day);

        Select selectAño = new Select(listaAño);
        selectAño.selectByVisibleText(year);
    }

    public void clicNextLocation(){
        waitFor(nextLocationButton).click();
    }

    public void clicNextDevices(){
        waitFor(nextDevices).click();
    }

    public void llenarSegundoFormulario(String codigoPostal, String pais){
        postalCode.clear();
        postalCode.sendKeys(codigoPostal);

        Select selectCountry = new Select(countryList);
        selectCountry.selectByVisibleText(pais);
    }

    public void llenarTercerFormulario(String computador, String so, String idioma, String marcaCelular, String modelo, String osCelular){

        waitFor(computer).click();
        getDriver().findElement(By.xpath("//div[normalize-space()='"+computador+"']")).click();

        waitFor(version).click();
        WebElement versionOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='"+so+"']"))
        );
        versionOption.click();

        waitFor(languaje).click();
        getDriver().findElement(By.xpath("//div[normalize-space()='"+idioma+"']")).click();

        waitFor(mobile).click();
        WebElement mobileOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='"+marcaCelular+"']"))
        );
        mobileOption.click();

        /*waitFor(model).click();
        WebElement modelOption1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='"+modelo+"']"))
        );
        modelOption1.click();

        waitFor(soMobile).click();
        WebElement soMobileOption2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='"+soMobile+"']"))
        );
        soMobileOption2.click();*/
    }

    public void llenarCuartoFormulario(String contrasena){
        password.sendKeys(contrasena);
        confirmPassword.sendKeys(contrasena);
        termOfUse.click();
        privacySetting.click();
    }

    public void clickNextLastStep(){
        waitFor(NextLastStep).click();
    }

    public void clickCompleteSetup(){
        waitFor(completeSetup).click();
    }

    public void validarPaginaFinal(){
        wait.until(ExpectedConditions.urlToBe("https://www.utest.com/welcome?from=signup"));
        Assert.assertTrue("La URL no es la esperada", getDriver().getCurrentUrl().equals("https://www.utest.com/welcome?from=signup"));
        System.out.println("si entra aqui");//sout para validar que si esté realizando el assert
    }
}
