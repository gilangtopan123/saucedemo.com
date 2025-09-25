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

CustomKeywords.'helper.LoginHelper.loginDefault'()

WebUI.verifyElementPresent(findTestObject('Inventory_Page/Txt_Swaglabs'), 10)

WebUI.click(findTestObject('Inventory_Page/Prd_Backpack'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('Inventory_Page/Prd_BikeLight'))

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'))

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('Inventory_Page/Prd_Jacket'))

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'))

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('Inventory_Page/Prd_Onesie'))

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'))

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('Inventory_Page/Prd_T-Shirt'))

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'))

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('Inventory_Page/Prd_T-Shirt (Red)'))

WebUI.click(findTestObject('Inventory_Page/button_Add to cart'))

WebUI.click(findTestObject('Inventory_Page/button_Back to products'))

WebUI.click(findTestObject('/Inventory_Page/Link_Cart'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Cart_Page/Txt_YourCart'), 10)

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_Remove'))

WebUI.click(findTestObject('Cart_Page/Btn_ContinueShopping'))

CustomKeywords.'helper.LogoutHelper.logout'()

WebUI.closeBrowser()


