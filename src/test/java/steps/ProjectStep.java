package steps;

import pages.LoginPage;
import pages.ProjectPage;

public class ProjectStep {

  LoginPage loginPage;
  ProjectPage projectPage;

  public ProjectStep() {
    loginPage = new LoginPage();
    projectPage = new ProjectPage();
  }

  public void checkCreateProject() {
    projectPage.waitOpen()
        .createProject("New project QASE")
        .openPage()
        .waitOpen();
  }

  public void checkDeletedProject() {
    projectPage.waitOpen()
        .deleteProject("New project QASE")
        .checkDeletedProject("New project QASE");
  }
}