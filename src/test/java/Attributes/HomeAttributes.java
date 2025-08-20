package Attributes;

import org.openqa.selenium.By;

public class HomeAttributes {
    public By logo = By.cssSelector(".app_logo");
    public By menu = By.cssSelector(".bm-burger-button > button");
    public By titleProducts = By.cssSelector(".product_label");
    public By btnsAddToCard = By.cssSelector(".btn_primary");
    public By shoppingCart = By.id("shopping_cart_container");
    public By products = By.cssSelector(".inventory_item");
}
