import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

/**
 * Gives every test case a fresh browser on the Conduit home page, and closes it after.
 * A fresh browser means no login or cookies carry over from the previous test.
 * If the test failed, a screenshot is saved first so the report shows what went wrong.
 */
class BrowserListener {

	@BeforeTestCase
	def openApp(TestCaseContext testCaseContext) {
		WebUI.openBrowser('')
		WebUI.setViewPortSize(1366, 900)
		WebUI.navigateToUrl(GlobalVariable.G_BaseUrl)
	}

	@AfterTestCase
	def screenshotOnFailureAndClose(TestCaseContext testCaseContext) {
		if (testCaseContext.getTestCaseStatus() in ['FAILED', 'ERROR']) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)
		}
		WebUI.closeBrowser(FailureHandling.OPTIONAL)
	}
}
