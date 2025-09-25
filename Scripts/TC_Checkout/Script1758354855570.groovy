import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.click(findTestObject('Cart_Page/Btn_Checkout'))

WebUI.verifyElementPresent(findTestObject('Confirmation_Page/Txt_Checkout'), 10)

WebUI.setText(findTestObject('Confirmation_Page/Txt_Fristname'), 'Gilang Topan')

WebUI.setText(findTestObject('Confirmation_Page/Txt_Lastname'), 'Bahari')

WebUI.setText(findTestObject('Confirmation_Page/Txt_Postalcode'), '10010')

WebUI.click(findTestObject('Confirmation_Page/Btn_continue'))

WebUI.verifyElementPresent(findTestObject('Overviwe_Page/Txt_Overviwe'), 10)

WebUI.click(findTestObject('Overviwe_Page/Btn_Finish'))

WebUI.verifyElementPresent(findTestObject('Complete_Page/Txt_Thankyou'), 10)

WebUI.click(findTestObject('Complete_Page/button_Back Home'))

CustomKeywords.'helper.LogoutHelper.logout'()

WebUI.delay(1)

WebUI.closeBrowser()