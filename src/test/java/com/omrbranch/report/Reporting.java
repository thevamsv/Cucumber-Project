package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting {

	public static void generateJvmReport(String jsonFile, String jvmReportPath) {

		// Create Configuration Object
		Configuration configuration = new Configuration(new File(jvmReportPath), "OMR Branch Web Automation Project");

		// Report Classifications
		configuration.addClassifications("Project", "OMR Branch Web Automation Project");
		configuration.addClassifications("Module", "Web Application");
		configuration.addClassifications("Browser", "Chrome");
		configuration.addClassifications("OS", "Windows 11");
		configuration.addClassifications("Automation Tool", "Selenium");
		configuration.addClassifications("Framework", "Selenium Java + Cucumber");
		configuration.addClassifications("Build Tool", "Maven");
		configuration.addClassifications("Environment", "QA");
		configuration.addClassifications("Execution", "Local");
		configuration.addClassifications("Author", "Vel");

		// Add JSON Report
		List<String> jsonFiles = new ArrayList<>();
		jsonFiles.add(jsonFile);

		// Generate JVM Report
		ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);

		reportBuilder.generateReports();
	}
}
