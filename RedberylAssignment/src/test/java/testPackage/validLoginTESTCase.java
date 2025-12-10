package testPackage;

import org.testng.annotations.Test;

import elementRepo.LoginPage;
import genericLibrary.Flib;

public class validLoginTESTCase {

	private static final String EXCEL_PATH = null;

	@Test
  public void validloginTC()
  {
	  String email = Flib.readDataFromExcel(EXCEL_PATH,"validcreads", 1, 0);
	String password = Flib.readDataFromExcel(EXCEL_PATH,"validcreads", 1, 1);
	  LoginPage lp = new LoginPage();
	  
	  lp.getEmailTextBox().sendKeys(email);
	  lp.getPasswordTextBox().sendKeys(password);
	  lp.getLoginButton().click();
	  
  }
}
