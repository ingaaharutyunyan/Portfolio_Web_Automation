import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import data.TestUsers
import internal.GlobalVariable
import pages.AuthPage
import pages.HeaderNav

// One real account for the rows that use "$existing" (e.g. right email, wrong password)
Map existing = TestUsers.createViaApi('neg')

TestData rows = findTestData('Data Files/invalid_logins')
List<String> failures = []

// Column names, cleaned of stray spaces/hidden characters, so a row can be read by name
List<String> columns = rows.getColumnNames().collect { it.replaceAll(/[^\w]/, '') }

for (int r = 1; r <= rows.getRowNumbers(); r++) {
	Map<String, String> row = [:]
	columns.eachWithIndex { String name, int i -> row[name] = rows.getValue(i + 1, r) ?: '' }

	String caseName = row.scenario
	String email    = row.email == '$existing' ? existing.email : row.email
	String password = row.password
	String expected = row.expected_error

	KeywordUtil.logInfo("Row ${r}: ${caseName}")
	try {
		WebUI.navigateToUrl(GlobalVariable.G_BaseUrl)
		AuthPage.openSignIn()
			.login(email, password)
			.verifyErrorShown(expected)
			.verifyStillOnForm()
		HeaderNav.verifyLoggedOut()
	} catch (Throwable e) {
		// Keep going so one bad row doesn't hide the others; report all at the end.
		WebUI.takeScreenshot(FailureHandling.OPTIONAL)
		failures << "${caseName}: ${e.message}"
	}
}

if (failures) {
	KeywordUtil.markFailed("${failures.size()} of ${rows.getRowNumbers()} rows failed:\n" + failures.join('\n'))
}
