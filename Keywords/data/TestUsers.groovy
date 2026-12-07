package data

import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import internal.GlobalVariable

/**
 * Test data for users.
 *
 * Every test makes its own new user with a unique name, so tests never depend on
 * each other or on what's already in the database, and can run in any order.
 */
class TestUsers {

	/** A brand-new user that doesn't exist yet: Map with username, email, password. */
	static Map newUser(String prefix = 'qa') {
		String id = "${System.currentTimeMillis()}${new Random().nextInt(1000)}"
		return [
			username: "${prefix}${id}",
			email   : "${prefix}${id}@example.test",
			password: GlobalVariable.G_TestPassword as String,
		]
	}

	/**
	 * Creates a user straight through the API (no browser), so tests that need an
	 * existing account don't have to click through sign-up first. Returns the user.
	 */
	static Map createViaApi(String prefix = 'qa') {
		Map user = newUser(prefix)
		Map response = post('/users', [user: user])
		assert response.user?.username == user.username : "API did not create the user: ${response}"
		return user
	}

	private static Map post(String path, Map body) {
		HttpURLConnection conn = (HttpURLConnection) new URL("${GlobalVariable.G_ApiUrl}${path}").openConnection()
		conn.requestMethod = 'POST'
		conn.doOutput = true
		conn.setRequestProperty('Content-Type', 'application/json')
		conn.outputStream.withWriter('UTF-8') { it << JsonOutput.toJson(body) }

		int status = conn.responseCode
		String text = (status < 400 ? conn.inputStream : conn.errorStream)?.getText('UTF-8') ?: '{}'
		assert status < 400 : "POST ${path} failed with HTTP ${status}: ${text}"
		return new JsonSlurper().parseText(text) as Map
	}
}
