package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

  @Test
  public void checkPositiveLogin() {
    loginStep.auth();
  }

  @Test
  public void checkNegativeLogin() {
    loginStep.negativeAuth();
  }
}