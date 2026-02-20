package Pages;

import com.microsoft.playwright.Frame;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage extends BasePage{

    public HomePage(Page page) {
        super(page);
    }

    public Locator inputfield() {
        return page.locator("//div[@id='entry_217822']//input[@placeholder='Search For Products']");
    }

    public Locator searchicon() {
        return page.locator("//button[normalize-space()='Search']");
    }

    public Locator homeicon() {
        return page.locator("//img[@alt='Poco Electro']");
    }
}