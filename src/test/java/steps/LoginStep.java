package steps;

import pages.LoginPage;
import pages.ProjectPage;
import utils.ConfigReader;

public class LoginStep {

  LoginPage loginPage;
  ProjectPage projectPage;
  String email = ConfigReader.getEmail();
  String password = ConfigReader.getPassword();

  public LoginStep() {
    loginPage = new LoginPage();
    projectPage = new ProjectPage();
  }

  public void auth() {

    loginPage.openPage()
        .login(email, password);
  }

  public void negativeAuth() {
    loginPage.openPage()
        .login(email, "");
    loginPage.checkErrorMessage("This field is required");
  }

}