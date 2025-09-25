import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

WebUI.openBrowser('')
WebUI.navigateToUrl(GlobalVariable.BASE_URL)

// pake variable dari DDT (username, password)
WebUI.setText(findTestObject('Login_Page/Txt_Username'), username)
WebUI.setText(findTestObject('Login_Page/Txt_Password'), password)
WebUI.click(findTestObject('Login_Page/Btn_Login'))

if (expected == 'success') {
    WebUI.verifyElementPresent(findTestObject('Inventory_Page/Txt_Swaglabs'), 10)
} else {
    WebUI.verifyElementPresent(findTestObject('Login_Page/Err_Login'), 10)
}

WebUI.closeBrowser()
