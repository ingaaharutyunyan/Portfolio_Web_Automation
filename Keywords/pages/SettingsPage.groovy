package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/** The "Your Settings" page. For now only used to log out; profile updates come later. */
class SettingsPage extends BasePage {

	// ---- Locators ----------------------------------------------------------
	static TestObject logoutButton() { xpath('settings_logout', "//button[contains(normalize-space(),'logout')]") }

	// ---- Navigation --------------------------------------------------------
	@Keyword static SettingsPage open() {
		HeaderNav.goToSettings()
		WebUI.waitForElementVisible(logoutButton(), timeout())
		return new SettingsPage()
	}

	// ---- Actions -----------------------------------------------------------
	void logout() {
		WebUI.click(logoutButton())
	}
}
