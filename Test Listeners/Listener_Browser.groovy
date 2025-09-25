import com.kms.katalon.core.annotation.*
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

class Listener_Browser {

    @BeforeTestSuite
    def beforeSuite(TestSuiteContext testSuiteContext) {
        WebUI.openBrowser('')
        WebUI.maximizeWindow()
        WebUI.navigateToUrl(GlobalVariable.BASE_URL)
        println ">>> Browser dibuka sebelum Test Suite dijalankan <<<"
    }

    @AfterTestSuite
    def afterSuite(TestSuiteContext testSuiteContext) {
        WebUI.closeBrowser()
        println ">>> Browser ditutup setelah Test Suite selesai <<<"
    }
}
