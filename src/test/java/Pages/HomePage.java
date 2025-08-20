package Pages;

import Attributes.HomeAttributes;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    HomeAttributes attributes = new HomeAttributes();

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public void validateAccessHome(){
        driver.findElement(attributes.logo).isDisplayed();
        driver.findElement(attributes.menu).isDisplayed();
        driver.findElement(attributes.menu).isDisplayed();
        driver.findElement(attributes.titleProducts).isDisplayed();
        driver.findElement(attributes.shoppingCart).isDisplayed();

        List<WebElement> btns = driver.findElements(attributes.btnsAddToCard);
        int qtdB = btns.size();
        System.out.println("Quantidade de Botões: " + qtdB);

        List<WebElement> products = driver.findElements(attributes.products);
        int qtdP = products.size();
        System.out.println("Quantidade de Produtos: " + qtdP);
    }
}

