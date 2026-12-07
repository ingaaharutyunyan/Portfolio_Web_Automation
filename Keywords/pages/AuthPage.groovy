package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * The "Sign in" and "Sign up" pages. They share one layout: the same email and
 * password fields, one submit button and the same error list; sign-up only adds Username.
 *
 * Use it fluently:  AuthPage.openSignUp().register(user)
 */
class AuthPage extends BasePage {

	// ---- Locators ----------------------------------------------------------
	static TestObject heading()        { css('auth_heading',  '.auth-page h1') }
	static TestObject usernameInput()  { css('auth_username', 'input[placeholder="Username"]') }
	static TestObject emailInput()     { css('auth_email',    'input[placeholder="Email"]') }
	static TestObject passwordInput()  { css('auth_password', 'input[placeholder="Password"]') }
	static TestObject submitButton()   { css('auth_submit',   '.auth-page form button') }
	static TestObject errorMessages()  { css('auth_errors',   '.error-messages li') }

	// ---- Navigation --------------------------------------------------------
	@Keyword static AuthPage openSignUp() {
		HeaderNav.goToSignUp()
		WebUI.verifyElementText(waitForHeading(), 'Sign up')
		return new AuthPage()
	}

	@Keyword static AuthPage openSignIn() {
		HeaderNav.goToSignIn()
		WebUI.verifyElementText(waitForHeading(), 'Sign in')
		return new AuthPage()
	}

	// ---- Actions -----------------------------------------------------------
	/** Fills in the sign-up form and submits it. user: Map with username, email, password. */
	AuthPage register(Map user) {
		fill(usernameInput(), user.username)
		fill(emailInput(), user.email)
		fill(passwordInput(), user.password)
		WebUI.click(submitButton())
		return this
	}

	/** Fills in the sign-in form and submits it. */
	AuthPage login(String email, String password) {
		fill(emailInput(), email)
		fill(passwordInput(), password)
		WebUI.click(submitButton())
		return this
	}

	// ---- Checks ------------------------------------------------------------
	/** Passes when an error is shown and (if given) one error line contains this text, case ignored. */
	AuthPage verifyErrorShown(String expectedText = null) {
		WebUI.waitForElementVisible(errorMessages(), timeout())
		if (expectedText) {
			List<String> errors = WebUI.findWebElements(errorMessages(), timeout())*.text
			assert errors.any { it.toLowerCase().contains(expectedText.toLowerCase()) } :
				"Expected an error containing '${expectedText}', but the page showed: ${errors}"
		}
		return this
	}

	/** Passes when we're still on the sign-in/sign-up form (the submit was rejected). */
	AuthPage verifyStillOnForm() {
		WebUI.verifyElementVisible(submitButton())
		return this
	}

	private static TestObject waitForHeading() {
		WebUI.waitForElementVisible(heading(), timeout())
		return heading()
	}
}
