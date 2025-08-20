package Pages;
import Attributes.LoginAttributes;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    LoginAttributes attributes = new LoginAttributes();

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void acessPlataform(){
        driver.get("https://www.saucedemo.com/v1/index.html");
    }
    public void validateAcess(){
        driver.findElement(attributes.logo).isDisplayed();
        driver.findElement(attributes.robot).isDisplayed();
        driver.findElement(attributes.usernameField).isDisplayed();
        driver.findElement(attributes.passwordField).isDisplayed();
        driver.findElement(attributes.btnLogin).isDisplayed();
    }
    public void fillLogin(String username, String password){
        driver.findElement(attributes.usernameField).sendKeys(username);
        driver.findElement(attributes.passwordField).sendKeys(password);
    }
    public void submitLogin(){
        driver.findElement(attributes.btnLogin).click();
    }
}
