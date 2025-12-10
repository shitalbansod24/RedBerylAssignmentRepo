package testPackage;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import elementRepo.LoginPage;
import elementRepo.SignUpPage;
import genericLibrary.BaseTest;
import genericLibrary.Flib;

public class ValidSignUpTest extends BaseTest {

    @Test
	public void validSignUpTC()
	{
		LoginPage lp = new LoginPage();
		lp.getCreateNewAccount().click();
		
	String fristname = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 0);
	String lastname = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 1);
    String day = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 2);
    String month = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 3);
    String year = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 4);
    String email = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 5);
    String password = Flib.readDataFromExcel(EXCEL_PATH, "registercreds", 1, 6);
    SignUpPage  sup = new SignUpPage();
    sup.getFirstNameTextbox().sendKeys(fristname);
    sup.getLastNameTextbox().sendKeys(lastname);
    
    Select dayselect = new Select(sup.getDayDropdown());
    dayselect.selectByVisibleText(day);
    Select monthselect = new Select(sup.getDayDropdown());
    monthselect.selectByVisibleText(month);
    Select yearselect = new Select(sup.getDayDropdown());
    yearselect.selectByVisibleText(year);
    
    sup.getFemaleRadioButton().click();
    
    sup.getMobileNumberTextBox().sendKeys(email);
    sup.getNewPasswordTextbox().sendKeys(password);
	
	}

}
