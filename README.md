Selenium TestNG Automation Framework (Sequential Execution)

This project utilizes Selenium WebDriver and TestNG to run sequential, cross-browser automation tests. The framework is designed to handle WebDriver initialization, teardown, and configuration via a central BaseClass and TestNG XML files.

Prerequisites

Java Development Kit (JDK) 11 or higher

Maven (for dependency management and build execution)

WebDrivers (Chrome, Firefox, Edge) installed and accessible, or managed by WebDriverManager (recommended).

Framework Structure

Path

Description

src/main/java/com/mycompany/base/BaseClass.java

Core Driver Management. Handles browser launch (@BeforeMethod), initial navigation, driver getter (getDriver()), and browser close (@AfterMethod).

src/main/java/com/mycompany/pages/

Page Object Model (POM). Contains classes for different application pages (e.g., LoginPage, ShoppingPage).

src/test/java/com/mycompany/tests/

Test Classes. Contains TestNG test methods (@Test) that extend BaseClass (e.g., LoginTest, HomePageTest).

testng-*.xml

Execution Configuration. Defines the sequence, browser, and URL parameters for test runs.

📦 Key Component: BaseClass.java

The BaseClass is the foundation of the framework. It ensures the WebDriver instance is correctly managed for sequential execution.

Key Features:

Sequential Driver: Uses a non-ThreadLocal, static WebDriver variable, ensuring one browser runs at a time.

Parameterized Setup: The @BeforeMethod method accepts parameters from testng.xml.

// Snippet from BaseClass.java
@Parameters({"browsers", "baseURLParam"}) 
public void setup(@Optional("chrome") String browsers, 
                  @Optional("[https://www.linkedin.com](https://www.linkedin.com)") String baseURLParam) { 
    // Logic to initialize WebDriver (chrome, firefox, or edge)
    // driver.get(baseURLParam); 
}



Driver Access: Test classes access the current driver instance via the inherited method: WebDriver driver = getDriver();.

📝 Test Case Coverage and Execution Details

The regression.xml file orchestrates the execution flow, ensuring the Home Page is validated before proceeding to the Login functionality.

Test Sequence

Test Class

Test Method

URL Tested

Description

01

HomePageTest

checkBrokenLinks

https://bugbug.io/blog/testing-frameworks/best-selenium-practice-websites/

Verifies the initial Home Page load and checks for broken links (Sanity/Smoke check).

02

LoginTest

testLoginFlow

https://yourwebsite.com/login

Executes a complete login scenario (username/password entry, submit) and verifies successful navigation to the next page (Critical Regression).

⚙️ Running Tests via TestNG XML

Tests are executed using a TestNG XML file, which defines the browser, the starting URL, and the sequence of test classes.

1. Structure of testng.xml

This is how you pass parameters and define your execution sequence:

<suite name="RegressionExecutionSuite" parallel="false">
    
    <!-- 1. Suite-level parameter for the browser -->
    <parameter name="browsers" value="chrome"/>
    
    <!-- 2. Test 1: Runs FIRST -->
    <test name="01_Homepage_Initial_Verification">
        <!-- 3. Test-level parameter for the URL (Must match 'baseURLParam' in BaseClass) -->
        <parameter name="baseURLParam" value="[https://bugbug.io/blog/testing-frameworks/best-selenium-practice-websites/](https://bugbug.io/blog/testing-frameworks/best-selenium-practice-websites/)"/> 
        <classes>
            <class name="com.mycompany.tests.HomePageTest"/>
        </classes>
    </test>
    
    <!-- 4. Test 2: Runs SECOND (after Test 1 finishes and browser is closed) -->
    <test name="02_LoginPage_Critical_Regression">
        <parameter name="baseURLParam" value="[https://yourwebsite.com/login](https://yourwebsite.com/login)"/>
        <classes>
            <class name="com.mycompany.tests.LoginTest"/>
        </classes>
    </test>
    
</suite>



2. Parameter Passing Rules

Parameter Name (in XML)

Target in Java

Default Value (in Java)

Purpose

browsers

String browsers

"chrome"

Selects the browser (chrome, firefox, edge).

baseURLParam

String baseURLParam

"https://www.linkedin.com"

The URL the test will open. If set in XML, it overrides the default. Must match the parameter name in the @Parameters annotation.

3. Execution Order

The <test> blocks inside the <suite> are executed in the exact order they are defined in the XML file (e.g., 01_... then 02_...).

The @BeforeMethod in BaseClass is run before each @Test method, and the @AfterMethod is run after each @Test method. This ensures a clean slate (browser launch and close) for every single test case.

🛠️ How to Run

Using Maven:

mvn test -DsuiteXmlFile=regression.xml

Framework STructure:
 <img width="745" height="447" alt="image" src="https://github.com/user-attachments/assets/10f5674e-0110-4951-a32b-f508f8fb86ee" />




Using IDE (IntelliJ/Eclipse):

Right-click the desired testng-*.xml file (e.g., regression.xml).

Select Run As > TestNG Suite.
