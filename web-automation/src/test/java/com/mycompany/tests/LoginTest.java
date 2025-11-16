package com.mycompany.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mycompany.base.BaseClass;

public class LoginTest extends BaseClass {
    
    // Smoke Test: Critical functionality check
    @Test(groups = {"smoke"})
    public void verifyPageTitleTest() {
    	System.out.println(" Test verifyPageTitle ");
        System.out.println("Running test on: " + driver.getCurrentUrl());
        String actualTitle = driver.getTitle();
        // Use a generic assertion since you haven't specified a website
        Assert.assertTrue(actualTitle.contains("LinkedIn"), "Page title verification failed!");
        System.out.println("Page Title: " + actualTitle);
    }

    // Sanity Test: Basic functionality check
    @Test(groups = {"sanity"})
    public void verifyURLContainsBaseURL() {
    	System.out.println(" Test verify urlContainsbaseURL ");
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains(baseUrl), "URL mismatch! Base URL not found in current URL.");
    }
    
    // Regression Test: In-depth check
    @Test(groups = {"regression"})
    public void verifySearchBoxIsDisplayed() {
    	System.out.println(" Test verify search box is displayed ");
        // Placeholder check for demonstration - replace with actual POM method call
        // For a real test, this would be: new HomePage(getDriver()).isSearchBoxPresent();
        System.out.println("Verifying search box is displayed (Placeholder)...");
        // Assert.assertTrue(true); // Assuming the check passed for now
    }
}