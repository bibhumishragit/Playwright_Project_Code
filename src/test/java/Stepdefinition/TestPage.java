package Stepdefinition;

import DriverManager.DriverInstance_Manager;
import Pages.HomePage;
import Utils.ReadConfig;
import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.lang.reflect.Type;
import java.util.List;

public class TestPage {
    private final Page testpageobj=DriverInstance_Manager.getInstance().getpage();
    private final HomePage homepage=new HomePage(testpageobj);

    @When("User navigate to home page")
    public void navigation() {
        testpageobj.navigate(ReadConfig.getProperty("baseURL"));
    }

    //@Test(dataProvider = "SearchProduct")
    @Then("Wait for the dashboard to be displayed")
    public void waitForDashboardToBeDisplayed(DataTable productname) throws InterruptedException {
        homepage.inputfield().click(new Locator.ClickOptions().setTimeout(2000));
        List<List<String>> testdata=productname.asLists(String.class);
        for(List<String> product:testdata){
            String productName=product.get(0);
            homepage.inputfield().fill(productName);
            Thread.sleep(2000);
            homepage.searchicon().click(new Locator.ClickOptions().setTimeout(2000));
            homepage.searchicon().waitFor(new Locator.WaitForOptions().setTimeout(5000));
            testpageobj.waitForLoadState(LoadState.NETWORKIDLE);
            testpageobj.waitForLoadState(LoadState.NETWORKIDLE);
            testpageobj.onDialog(Dialog::accept);
            testpageobj.onConsoleMessage(System.out::println);
            testpageobj.onDownload(download-> System.out.println(download.suggestedFilename()));
        }
        /*homepage.inputfield().click(new Locator.ClickOptions().setTimeout(2000));
        homepage.inputfield().fill(prodtname);
        Thread.sleep(2000);
        //homepage.searchicon().click(new Locator.ClickOptions().setTimeout(2000));
        testpageobj.keyboard().press("Enter");*/
        Thread.sleep(2000);
    }

    @Then("User clicks Home icon")
    public void clickHomeIcon() throws InterruptedException{
        homepage.homeicon().click(new Locator.ClickOptions().setTimeout(2000));
        Thread.sleep(5000);
    }
}
