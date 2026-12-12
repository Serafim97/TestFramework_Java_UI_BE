import java.util.ArrayList;
import java.util.List;

public class TestRunner {

    public static void main(String[] args) {
        List<TestCase> tests = new ArrayList<>();
        TestCase loginTest = new LoginTest("Login");
        TestCase checkoutTest = new CheckoutTest("Checkout");
        TestCase logoutTest = new LogoutTest("Logout");

        tests.add(loginTest);
        tests.add(checkoutTest);
        tests.add(logoutTest);

        for(TestCase t : tests){
            t.logTestStart();
            t.execute();
            System.out.println("\n");
        }
    }
}