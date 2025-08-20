package steps;

import Pages.HomePage;
import Pages.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CN001_login_com_usuario_valido {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @Before
    public void setup() {
        driver = new FirefoxDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }
    @After
    public void finishDriver() {driver.quit();}

    @Given("que o cliente deseje realizar o login")
    public void que_o_cliente_deseje_realizar_o_login() {
        loginPage.acessPlataform();
        loginPage.validateAcess();
    }

    @And("informe um {string} e {string} validos")
    public void preenchaLogin(String user, String passwd) {
        loginPage.fillLogin(user,passwd);
    }

    @When("clicar no botão de login")
    public void cliqueEmLogin() {
        loginPage.submitLogin();
    }

    @Then("ele será redirecionado para a tela de produtos")
    public void eleSeraRedirecionadoParaATelaDeProdutos() {
        homePage.validateAccessHome();
    }

}
