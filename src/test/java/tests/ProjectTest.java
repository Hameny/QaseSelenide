package tests;

import org.testng.annotations.Test;

public class ProjectTest extends BaseTest {

  @Test
  public void checkCreatedProject() {
    loginStep.auth();
    projectStep.checkCreateProject();
  }

  @Test
  public void checkCreateAndDeletedProject() {
    loginStep.auth();
    projectStep.checkCreateProject();
    projectStep.checkDeletedProject();
  }

  @Test
  public void checkDeletedProject() {
    loginStep.auth();
    projectStep.checkDeletedProject();
  }
}