public abstract class TestCase {

    private String testName;

    public String getTestName() {
        return testName;
    }

    public TestCase(String testName) {
        this.testName = testName;
    }

    public void logTestStart() {
        System.out.println("Starting test: " + this.getTestName());
    }

    public abstract void execute();
}
