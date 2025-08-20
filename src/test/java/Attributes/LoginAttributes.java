package Attributes;

import org.openqa.selenium.By;

public class LoginAttributes {
    public By logo = By.cssSelector(".login_logo");
    public By robot = By.cssSelector(".bot_column");
    public By usernameField = By.cssSelector("*[data-test=\"username\"]");
    public By passwordField = By.cssSelector("*[data-test=\"password\"]");
    public By btnLogin = By.id("login-button");
}
