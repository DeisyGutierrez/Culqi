package pages;


import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {
    @FindBy(xpath = "//a[@href='/login']")
    public WebElementFacade loginSignUpBtn;
    @FindBy(xpath = "//input[@data-qa='login-email']")
    public WebElementFacade emailTxt;
    @FindBy(xpath = "//input[@data-qa='login-password']")
    public WebElementFacade passwordTxt;
    @FindBy(xpath = "//button[@data-qa='login-button']")
    public WebElementFacade loginBtn;
    @FindBy(xpath = "//i[@class='fa fa-user']/ancestor::a")
    public WebElementFacade loggedInLbl;
    @FindBy(xpath = "//p[@style='color: red;']")
    public WebElementFacade mensajeErrorLbl;
}
