package DriverManager;

import com.microsoft.playwright.*;


public class DriverInstance_Manager {

    private static DriverInstance_Manager instance;
    private Playwright playwright;
    private Browser browser;
    private BrowserContext browserContext;
    private Page page;

    private DriverInstance_Manager(){}

    public static DriverInstance_Manager getInstance(){
        if(instance==null){
            instance=new DriverInstance_Manager();
        }
        return instance;
    }

    public void createplaywright(String  browsertype){
        playwright=Playwright.create();
        switch (browsertype){
            case "ch":
                System.out.println("Launching Chrome Browser");
                browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "ff":
                System.out.println("Launching Firefox Browser");
                browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "wk":
                System.out.println("Launching Webkit Browser");
                browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
        }

        browserContext= browser.newContext(new Browser.NewContextOptions().setViewportSize(1920, 1080));
        page=browserContext.newPage();
    }

    public Page getpage(){
        return page;
    }

    public void closeplaywwright(){
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        page = null;
        browserContext=null;
        browser = null;
        playwright = null;
        instance = null;
    }
}
