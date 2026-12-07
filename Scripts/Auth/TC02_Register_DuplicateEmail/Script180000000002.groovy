import data.TestUsers
import pages.AuthPage
import pages.HeaderNav

// Given an email that already belongs to an account
Map existing = TestUsers.createViaApi('dupe')

// When someone tries to sign up again with that email (but a new username)
Map attempt = TestUsers.newUser('dupe2') + [email: existing.email]
AuthPage.openSignUp()
	.register(attempt)
	// Then sign-up is rejected and they stay logged out
	.verifyErrorShown('taken')
	.verifyStillOnForm()

HeaderNav.verifyLoggedOut()
