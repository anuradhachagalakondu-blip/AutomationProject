# Automation Testing Project

## Project Overview
This is a Selenium Automation Testing Project developed using Java, Selenium WebDriver, and TestNG.  
The project automates web application testing and follows a real-time automation framework structure.

This project is designed for:
- Automation Testing Practice
- Real-time Project Understanding
- Interview Demonstration
- GitHub Portfolio

---

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Eclipse IDE
- Git & GitHub

---

## Project Structure

AutomationProject
│
├── src/test/java
│   ├── base
│   │   └── BaseClass.java
│   │
│   ├── tests
│   │   └── LoginTest.java
│
├── testng.xml
└── README.md

---

## Features

- Browser Launch
- Web Page Automation
- TestNG Execution
- Base Class Setup
- Reusable Framework Structure
- Easy Test Execution

---

## Base Class Example

```java
@BeforeMethod
public void setup() {
    driver = new ChromeDriver();
    driver.get("https://example.com");
}

@AfterMethod
public void tearDown() {
    driver.quit();
}
```

---

## How to Run Project

### Step 1: Clone Repository

```
git clone https://github.com/yourusername/AutomationProject.git
```

### Step 2: Open in Eclipse

Import project into Eclipse IDE

### Step 3: Run Tests

Right Click → Run As → TestNG Test

---

## Test Execution Flow

1. Browser Opens  
2. Website Loads  
3. Test Executes  
4. Browser Closes  

---

## Why Browser Opens and Closes Quickly

Browser closes automatically because:

```
driver.quit();
```

is used in **@AfterMethod**

---

## Real-Time Use Cases

- E-commerce Website Testing  
- Login Page Testing  
- Functional Testing  
- Regression Testing  
- Smoke Testing  

---

## Interview Explanation

This project is developed using Selenium WebDriver with Java and TestNG.  
It uses BaseClass for browser setup and teardown.  
Test cases are executed using TestNG framework.

---

## Author

Anuradha  
Automation Testing Learner
