package Utils;

import org.testng.annotations.DataProvider;

public class Test_Data {
    @DataProvider(name="SearchProduct")
    public Object[][] searchproduct(){
        return new Object[][]{
                {"I Phone 12"},
                {"Samsung S25"},
                {"I Phone 13 Pro"},
                {"Samsung S25 Ultra"}
        };
    }
}
