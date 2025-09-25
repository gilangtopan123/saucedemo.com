package helper

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

public class LogoutHelper {
	@Keyword
	def logout() {
		WebUI.click(findTestObject('Logout_Page/Btn_OpenMenu'))
		WebUI.click(findTestObject('Logout_Page/Btn_Logout'))
	}
}
