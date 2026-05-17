# Checkboxes Assignment

This is a simple Selenium project for my QA Testing class. It tests whether a checkbox on a webpage can be checked and unchecked properly.

## What it does

The test opens this page: [https://www.ironspider.ca/forms/checkradio.htm](https://www.ironspider.ca/forms/checkradio.htm)

Then it:
1. Finds the "Red" checkbox using XPath
2. Checks that it is **not** selected at first
3. Clicks it to select it
4. Checks that it **is** selected
5. Clicks it again to unselect it
6. Checks that it is **not** selected again



## How to run

1. Open the project in Eclipse (or any IDE with Maven)
2. Make sure you have Chrome browser installed
3. Run the `checkingBoxes.java` file as a **TestNG Test**

## Screenshot

Below is a screenshot of the code and the test result:

![Code and Run Result](images/code&run.png)
