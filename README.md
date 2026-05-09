# SauceDemo Selenium Automation Framework

A robust Selenium Automation Testing Framework built using **Java**, **Selenium WebDriver**, **TestNG**, and **Page Object Model (POM)** to automate end-to-end testing scenarios for the SauceDemo application.

---

## 📌 Project Overview

This project automates major user workflows of the SauceDemo e-commerce application including:

- Invalid Login Validation
- Valid User Login
- Product Filtering & Sorting
- Add to Cart Functionality
- Checkout & Order Confirmation

The framework follows industry-standard automation practices such as:

- Page Object Model (POM)
- Reusable Utility Classes
- TestNG Assertions & Annotations
- Scalable Folder Structure
- Clean & Maintainable Codebase

---

# 🚀 Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Selenium WebDriver | Browser Automation |
| TestNG | Test Execution Framework |
| Maven | Dependency Management |
| IntelliJ IDEA | IDE |
| ChromeDriver | Browser Driver |
| Git & GitHub | Version Control |

---

# 📂 Project Structure

```bash
SauceDemo-Selenium-Framework/
│
├── src/
│   ├── main/java/
│   │   ├── base/
│   │   │   └── BaseClass.java
│   │   │
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── InventoryPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutInformationPage.java
│   │   │   └── CheckoutCompletePage.java
│   │   │
│   │   └── utils/
│   │       ├── ConfigReader.java
│   │       └── WaitUtils.java
│   │
│   └── test/java/
│       ├── tests/
│       │   ├── login/
│       │   ├── inventory/
│       │   ├── cart/
│       │   └── checkout/
│       │
│       └── listeners/
│
├── screenshots/
├── reports/
├── test-output/
├── pom.xml
├── testng.xml
└── README.md
```

---

# ✅ Automated Test Scenarios

## 1️⃣ Login with Invalid User

### Objective
Verify that a locked-out user receives the correct error message.

### Test Data

```text
Username: locked_out_user
Password: secret_sauce
```

### Validations

- Error banner should be displayed
- Error message should contain:

```text
"Sorry, this user has been locked out."
```

---

## 2️⃣ Login with Valid User

### Objective
Verify that a standard user can successfully log in.

### Test Data

```text
Username: standard_user
Password: secret_sauce
```

### Validations

- User redirects to inventory page
- URL contains:

```text
inventory.html
```

---

## 3️⃣ Filter Products by Name & Price

### Objective
Verify sorting functionality works correctly.

### Scenarios Covered

- Sort by Name (Z → A)
- Sort by Price (Low → High)

### Validations

- Products sorted in reverse alphabetical order
- Prices sorted in ascending order

---

## 4️⃣ Add Items to Cart

### Objective
Verify products can be added to cart successfully.

### Products Added

- Sauce Labs Backpack
- Sauce Labs Bike Light

### Validations

- Cart badge count equals 2
- Both items appear in cart page

---

## 5️⃣ Perform Checkout

### Objective
Verify complete purchase flow.

### Checkout Information

```text
First Name: Safal
Last Name: Dangal
Zip Code: 44600
```

### Validations

- Order completion message appears:

```text
"Thank you for your order!"
```

---

# ⚙️ Installation & Setup

## 1️⃣ Clone Repository

```bash
git clone git@github.com:SafalDangal/SauceDemo.git
```

---

## 2️⃣ Open in IntelliJ IDEA

- Open IntelliJ
- Click **Open**
- Select project folder

---

## 3️⃣ Install Dependencies

Maven will automatically install dependencies from:

```xml
pom.xml
```

Or run:

```bash
mvn clean install
```

---

# ▶️ Running Tests

## Run All Tests

```bash
mvn test
```

---

## Run Using TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

---

# 📊 Test Reports

After execution:

```bash
/test-output/index.html
```

Open the report in browser to view:

- Passed Tests
- Failed Tests
- Execution Time
- Logs

---

# 🧪 Sample Test Case

```java
@Test
public void validLoginTest() {
    LoginPage loginPage = new LoginPage(driver);

    loginPage.loginAs("standard_user", "secret_sauce");

    InventoryPage inventoryPage = new InventoryPage(driver);

    Assert.assertTrue(inventoryPage.isOnInventoryPage());
}
```

# 📸 Application Under Test

### Website

https://www.saucedemo.com/

---

# 👨‍💻 Author

Safal Dangal

---


