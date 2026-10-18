public abstract class TestCase {

    protected String testName;

    public TestCase(String testName){
        testName = testName;
    }

    public abstract void execute();
}
