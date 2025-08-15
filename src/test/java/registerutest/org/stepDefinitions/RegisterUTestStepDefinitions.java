package registerutest.org.stepDefinitions;

import com.itextpdf.text.DocumentException;
import registerutest.org.pages.RegisterUTest;
import registerutest.org.utils.ReporteEjecucion;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

import java.io.IOException;


public class RegisterUTestStepDefinitions {

    @Managed
    WebDriver driver;

    public RegisterUTest registerUTest;
    private ReporteEjecucion reporteEjecucion = new ReporteEjecucion();

    @Given("Accedo a la Pagina de UTest y hago clic en Join Now")
    public void accedoALaPaginaDeDemoQA(){
        registerUTest.openUrlPrueba("https://www.utest.com/");
        registerUTest.clicJoinNow();
    }

    @When("Completo los campos de manera correcta {string} {string} {string} {string} {string} {string} {string} {string}")
    public void completoLosCamposDeManeraCorrecta(String nombre, String apellido, String correo, String mes, String dia, String anno, String codigoPostal, String pais) throws InterruptedException {
        registerUTest.llenarPrimerFormulario(nombre, apellido, correo, mes, dia, anno);
        registerUTest.clicNextLocation();
        Thread.sleep(2000); //Espera a que se auto detecte el código postal y el pais para poder ingresar los datos parametrizados.
        registerUTest.llenarSegundoFormulario(codigoPostal, pais);
        registerUTest.clicNextDevices();

        // Write code here that turns the phrase above into concrete actions

    }

    @And("Completo los campos de dispositivos de manera correcta {string} {string} {string} {string} {string} {string}")
    public void completoLosCamposDispositivos(String computador, String so, String idioma, String marcaCelular, String modelo, String osCelular) throws InterruptedException {
        registerUTest.llenarTercerFormulario(computador, so, idioma, marcaCelular, modelo, osCelular);
        registerUTest.clickNextLastStep();
    }

    @And("Ingreso la contraseña, confirmo la contraseña y acepto los terminos {string}")
    public void ingreso_la_contrasena_confirmo_la_contrasena_y_acepto_los_terminos(String password) throws InterruptedException {
        registerUTest.llenarCuartoFormulario(password);
        registerUTest.clickCompleteSetup();
        Thread.sleep(9000);
    }

    @Then("Valido que se envie de manera correcta")
    public void validoQueSeEnvieDeManeraCorrecta() throws IOException {
        ReporteEjecucion.screenshot(driver, "Validacion Exitosa");
        //registerDemoQAPages.validarPaginaFinal();
        try {
            ReporteEjecucion.reportePDF("screenshot/Validacion Exitosa.png", "Reporte Final.pdf");
        }catch (DocumentException | IOException e){
            e.printStackTrace();
            System.out.println("Error Generar Pdf");
        }

        registerUTest.validarPaginaFinal();

    }

}
