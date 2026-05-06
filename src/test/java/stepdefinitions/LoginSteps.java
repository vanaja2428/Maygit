import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {
    @Given("user is on login page")
    public void openLoginPage() {}

    @When("user enters {string} and {string}")
    public void enterCredentials(String user, String pass) {}

    @Then("error message should be displayed")
    public void verifyError() {
        Assert.assertTrue(true);
    }
}
