package reports;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.provar.core.testapi.ITestExecutionContext;
import com.provar.core.testapi.annotations.TestExecutionContext;
import com.provar.core.testapi.annotations.TestRunExporter;
import com.provar.testrunner.AbstractTestRunMonitor;
import com.provar.testrunner.ITestRunExporter;
import com.provar.testrunner.api.IExecutionItem;
import com.provar.testrunner.exporters.TestCaseReportingOptions;

public class TestRunMonitorDemo extends AbstractTestRunMonitor {
    @TestRunExporter
    private ITestRunExporter pdfExporter;
    
    @TestRunExporter(mimetype="application/csv")
    private ITestRunExporter csvExporter;
    
    @TestExecutionContext
    private ITestExecutionContext testExec;
    
    String pdfPath;
    FileWriter fileWriter = null;
    String fileName = "ProvarTestRunExport";
    static int i = 1;
    TestCaseReportingOptions testCaseReportingOptions = new TestCaseReportingOptions(true, false, true, true, true, true, true, false, true);
    
    File reportsDir;
    
    public void initialize() {
        // Get the current date and time for unique folder naming
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

        // Modify the reportsDir to include the timestamp
        reportsDir = new File(testExec.getProjectPath() + File.separator + "Reports" + File.separator + "TestRun_" + timestamp);
        
        // Create the folder if it doesn't exist
        if (!reportsDir.exists()) {
            reportsDir.mkdirs();
        }

        // Set the pdfPath to the project path
        pdfPath = this.testExec.getProjectPath();
        
        // Create and write to the CSV file inside the timestamped folder
        try {
            fileWriter = new FileWriter(reportsDir.getAbsoluteFile() + "\\" + fileName + ".csv", false);
            fileWriter.write("run id, started, ended, path, name, successful, skipped, failed, total, failure Message\n");
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void writeTestCaseExecution(IExecutionItem executionItem) {
        try {
            // Export the test case execution in PDF format
            pdfExporter.exportExecutionItem(getRuntimeConfiguration(), pdfPath, executionItem, getTestArtifactsPath(), testCaseReportingOptions, null, true, "pdf", null, null, testExec.getRunId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try {
            // Append the test case execution result to the CSV file
            fileWriter = new FileWriter(reportsDir.getAbsoluteFile() + "\\" + fileName + ".csv", true);
            csvExporter.exportExecutionItem(null, null, executionItem, null, null, null, false, "csv", fileWriter, ",", testExec.getRunId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void writeTestRunSummary(IExecutionItem rootExecutionItem) {
        try {
            // Export the summary in PDF format
            pdfExporter.exportExecutionItem(getRuntimeConfiguration(), (reportsDir.getAbsoluteFile() + "\\" + "Summary.pdf"), rootExecutionItem, getTestArtifactsPath(), testCaseReportingOptions, null, false, "pdf", fileWriter, ",", testExec.getRunId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try {
            // Append the summary result to the CSV file
            fileWriter = new FileWriter(reportsDir.getAbsoluteFile() + "\\" + fileName + ".csv", true);
            csvExporter.exportExecutionSummary(rootExecutionItem, fileWriter, ",");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
