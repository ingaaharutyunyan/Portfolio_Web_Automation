import data.TestUsers
import pages.AuthPage
import pages.HeaderNav

// Given a visitor who has never signed up
Map user = TestUsers.newUser('signup')

// When they register through the Sign up page
AuthPage.openSignUp().register(user)

// Then they are logged in as that user
HeaderNav.verifyLoggedInAs(user.username)
