package pages

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

/**
 * Shared helpers for every page class.
 *
 * Locators live in the page classes as CSS selectors (not in the Object Repository),
 * so a page and everything it needs to find its elements are in one reviewable file.
 */
abstract class BasePage {

	static final FailureHandling OPTIONAL = FailureHandling.OPTIONAL

	/** Builds a Katalon TestObject from a CSS selector. */
	static TestObject css(String name, String selector) {
		TestObject to = new TestObject(name)
		to.addProperty('css', ConditionType.EQUALS, selector)
		return to
	}

	/** Builds a Katalon TestObject from an XPath. Use only when CSS can't express it (e.g. matching text). */
	static TestObject xpath(String name, String expression) {
		TestObject to = new TestObject(name)
		to.addProperty('xpath', ConditionType.EQUALS, expression)
		return to
	}

	static int timeout() { GlobalVariable.G_Timeout as int }

	/** Clears a field and types into it. An empty value just leaves the field empty. */
	static void fill(TestObject field, String value) {
		WebUI.waitForElementVisible(field, timeout())
		WebUI.clearText(field)
		if (value) {
			WebUI.setText(field, value)
		}
	}
}
