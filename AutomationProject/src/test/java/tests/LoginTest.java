package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void loginTest() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

    }
}