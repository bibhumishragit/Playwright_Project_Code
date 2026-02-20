package Utils;

import DriverManager.DriverInstance_Manager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setup(){
        DriverInstance_Manager.getInstance().createplaywright(ReadConfig.getProperty("Browseer"));
    }

    @After
    public void teardown(){
        DriverInstance_Manager.getInstance().closeplaywwright();
    }
}
