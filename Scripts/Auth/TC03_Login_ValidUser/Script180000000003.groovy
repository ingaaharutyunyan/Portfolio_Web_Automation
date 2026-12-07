import data.TestUsers
import pages.AuthPage
import pages.HeaderNav

// Given a registered user (created through the API, so this test only exercises sign-in)
Map user = TestUsers.createViaApi('login')

// When they sign in with the right email and password
AuthPage.openSignIn().login(user.email, user.password)

// Then they are logged in
HeaderNav.verifyLoggedInAs(user.username)
