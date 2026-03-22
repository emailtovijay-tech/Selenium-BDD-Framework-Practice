package Utilites;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

public class JUnitExtentListener extends RunListener {

    private static ExtentReports extent = Utilites.ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void testStarted(Description description) {
        ExtentTest extentTest = extent.createTest(description.getMethodName());
        test.set(extentTest);
    }

    @Override
    public void testFinished(Description description) {
        test.get().pass("Test Passed");
    }

    @Override
    public void testFailure(Failure failure) {
        test.get().fail(failure.getException());
    }

    @Override
    public void testIgnored(Description description) {
        test.get().skip("Test Skipped");
    }

    @Override
    public void testRunFinished(org.junit.runner.Result result) {
        extent.flush(); // Generate final report
    }
}
