package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.ExcelWriter;

public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        ExcelWriter.writeResult(result.getName(), "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExcelWriter.writeResult(result.getName(), "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExcelWriter.writeResult(result.getName(), "SKIP");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExcelWriter.saveExcel();
    }
}
