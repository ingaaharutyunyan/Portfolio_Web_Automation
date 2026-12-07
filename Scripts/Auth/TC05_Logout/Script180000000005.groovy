import data.TestUsers
import pages.AuthPage
import pages.HeaderNav
import pages.SettingsPage

// Given a logged-in user
Map user = TestUsers.createViaApi('logout')
AuthPage.openSignIn().login(user.email, user.password)
HeaderNav.verifyLoggedInAs(user.username)

// When they log out from Settings
SettingsPage.open().logout()

// Then the header shows "Sign in" again
HeaderNav.verifyLoggedOut()
