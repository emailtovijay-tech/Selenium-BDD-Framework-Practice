package stepDefinitions;

import Utilites.LoggerUtil;
import io.cucumber.java.en.*;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRotY;
import pageObjects.Dashboard;

public class DashboardSteps
{
    Dashboard objDash = new Dashboard(Hooks.driver);

    @When("User closes the dialog")
    public void user_closes_the_dialog() throws InterruptedException
    {
     objDash.closedialog();
        LoggerUtil.info("Closing the dialog");
    }

    @When("User clicks on user icon")
    public void user_clicks_on_user_icon() throws InterruptedException
    {
        try {
            objDash.clickusericon();
            LoggerUtil.info("Not found the user icon");
        }
        catch (Exception e) {
            System.out.println("Not found element due to :" + e);
        }
    }

    @When("User clicks on Logout option")
    public void user_clicks_on_logout_option() throws InterruptedException
    {
        objDash.clicklogout();
        LoggerUtil.info("Click on Logout option");
    }

    @Then("User should get logged out from the Website")
    public void user_should_get_logged_out_from_the_website() throws InterruptedException {
         objDash.verifyLoginpagetitile();
         LoggerUtil.info("After Logout, Login screen is showing");
    }


}
