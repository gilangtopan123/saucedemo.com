package helper

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable


public class LoginHelper {

	@Keyword
	def loginDefault() {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(GlobalVariable.BASE_URL)
		WebUI.setText(findTestObject('Login_Page/Txt_Username'), GlobalVariable.USERNAME)
		WebUI.setText(findTestObject('Login_Page/Txt_Password'), GlobalVariable.PASSWORD)
		WebUI.click(findTestObject('Login_Page/Btn_Login'))
		WebUI.verifyElementPresent(findTestObject('Inventory_Page/Txt_Swaglabs'), 10)
	}

	@Keyword
	def loginAs(String username, String password) {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(GlobalVariable.BASE_URL)
		WebUI.setText(findTestObject('Login_Page/Txt_Username'), username)
		WebUI.setText(findTestObject('Login_Page/Txt_Password'), password) // kalau plain text
		WebUI.click(findTestObject('Login_Page/Btn_Login'))
	}
}
