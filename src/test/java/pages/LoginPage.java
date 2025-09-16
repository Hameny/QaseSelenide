package pages;

import static com.codeborne.selenide.Selenide.*;

import com.codeborne.selenide.Condition;

public class LoginPage {

  private final String USER_FIELD = "[name=email]";
  private final String PASSWORD_FIELD = "[name='password']";
  private final String ERROR_MESSAGE = "//small";

  public LoginPage openPage() {
    open("/login");
    return this;
  }

  public ProjectPage login(String user, String password) {
    $(USER_FIELD).setValue(user);
    $(PASSWORD_FIELD).setValue(password).submit();
    return new ProjectPage();
  }
  public LoginPage checkErrorMessage(String error) {
    $x(ERROR_MESSAGE).shouldHave(Condition.text(error));
    return this;
  }
}