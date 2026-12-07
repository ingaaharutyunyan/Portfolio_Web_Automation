package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * The top navigation bar, shown on every page.
 * Logged out it has "Sign in" / "Sign up"; logged in it has "Settings" and the username.
 */
class HeaderNav extends BasePage {

	// ---- Locators ----------------------------------------------------------
	static TestObject signInLink()  { xpath('nav_signIn',  "//nav//a[normalize-space()='Sign in']") }
	static TestObject signUpLink()  { xpath('nav_signUp',  "//nav//a[normalize-space()='Sign up']") }
	static TestObject settingsLink(){ xpath('nav_settings', "//nav//a[contains(normalize-space(),'Settings')]") }
	static TestObject userLink(String username) {
		xpath("nav_user_${username}", "//nav//a[normalize-space()='${username}']")
	}

	// ---- Actions -----------------------------------------------------------
	@Keyword static void goToSignIn() { WebUI.click(signInLink()) }
	@Keyword static void goToSignUp() { WebUI.click(signUpLink()) }
	@Keyword static void goToSettings() { WebUI.click(settingsLink()) }

	// ---- Checks ------------------------------------------------------------
	/** Passes when the header shows this user's name, i.e. they are logged in. */
	@Keyword static void verifyLoggedInAs(String username) {
		WebUI.verifyElementVisible(waitFor(userLink(username)))
	}

	/** Passes when the header shows "Sign in", i.e. nobody is logged in. */
	@Keyword static void verifyLoggedOut() {
		WebUI.verifyElementVisible(waitFor(signInLink()))
	}

	private static TestObject waitFor(TestObject to) {
		WebUI.waitForElementVisible(to, timeout())
		return to
	}
}
