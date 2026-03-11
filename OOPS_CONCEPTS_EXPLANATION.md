# OOPs Concepts Used in Framework - Interview Explanation

---

## **Question: "Where have you used OOPs concepts in your framework?"**

---

## **Answer:**

"Yes, I have extensively used all four pillars of Object-Oriented Programming in my framework. Let me explain each concept with practical examples from my framework."

---

## **1. ENCAPSULATION**

"**Encapsulation** means binding data and methods together in a single unit and hiding internal implementation details.

**In my framework:**

In all my **Page Object classes**, I have used encapsulation. For example, in LoginPage.java, I have declared all web elements as **private** using @FindBy annotations, and I have created **public methods** to interact with those elements.

```java
public class LoginPage {
    @FindBy(id = "input-email")
    private WebElement txtEmail;  // Private - hidden from outside
    
    @FindBy(id = "input-password")
    private WebElement txtPassword;  // Private - hidden from outside
    
    // Public method to access private element
    public void enterEmail(String email) {
        txtEmail.sendKeys(email);
    }
    
    // Public method to access private element
    public void enterPassword(String password) {
        txtPassword.sendKeys(password);
    }
}
```

So the test classes cannot directly access the web elements. They can only use the public methods like enterEmail() and enterPassword(). This way, the internal implementation is hidden, and if I need to change how email is entered, I only modify the method, not all test cases.

Similarly, in my **BaseClass**, I have encapsulated the WebDriver instance and configuration details. Test classes don't directly access the driver; they inherit it through the BaseClass."

---

## **2. INHERITANCE**

"**Inheritance** means one class acquiring properties and methods from another class, promoting code reusability.

**In my framework:**

All my **test classes inherit from BaseClass**. For example:

```java
public class BaseClass {
    public static WebDriver driver;
    public static Logger logger;
    
    @BeforeClass
    public void setup() {
        // Initialize driver, logger, navigate to URL
    }
    
    @AfterClass
    public void teardown() {
        // Close browser
    }
}

public class TC02_LoginTest extends BaseClass {
    @Test
    public void verifyLogin() {
        // Can directly use driver and logger from BaseClass
        HomePage homePage = new HomePage(driver);
    }
}
```

By extending BaseClass, all test classes automatically get access to the driver, logger, setup, and teardown methods. I don't need to write browser initialization code in every test class. This is **code reusability** through inheritance.

Similarly, all my **Page Object classes inherit from BasePage**:

```java
public class BasePage {
    WebDriver driver;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);  // Calling parent constructor
    }
}
```

This way, PageFactory initialization is done in the parent class, and all page classes inherit this functionality."

---

## **3. POLYMORPHISM**

"**Polymorphism** means one thing taking many forms. It can be achieved through method overloading and method overriding.

**In my framework:**

**Method Overloading (Compile-time Polymorphism):**

In my **WaitUtility** class, I have overloaded wait methods:

```java
public class WaitUtility {
    // Wait with default timeout
    public void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    // Wait with custom timeout - Same method name, different parameters
    public void waitForElement(WebElement element, int timeout) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        customWait.until(ExpectedConditions.visibilityOf(element));
    }
}
```

Same method name 'waitForElement' but different parameters - this is method overloading.

**Method Overriding (Runtime Polymorphism):**

In my **BaseClass** and test classes:

```java
public class BaseClass {
    @BeforeClass
    public void setup() {
        // Common setup for all tests
        driver = new ChromeDriver();
    }
}

public class TC02_LoginTest extends BaseClass {
    @Override
    @BeforeClass
    public void setup() {
        super.setup();  // Call parent setup
        // Additional setup specific to login tests
        logger.info("Login test specific setup");
    }
}
```

Here, the child class overrides the parent class method to provide specific implementation.

Also, **WebDriver interface** itself is an example of polymorphism:

```java
WebDriver driver = new ChromeDriver();  // ChromeDriver implementing WebDriver
// OR
WebDriver driver = new FirefoxDriver(); // FirefoxDriver implementing WebDriver
```

Same WebDriver reference can point to different browser implementations - this is runtime polymorphism."

---

## **4. ABSTRACTION**

"**Abstraction** means hiding complex implementation details and showing only essential features.

**In my framework:**

**Interface-based Abstraction:**

Selenium's **WebDriver** itself is an interface, and we use ChromeDriver, FirefoxDriver, or EdgeDriver implementations:

```java
WebDriver driver = new ChromeDriver();
```

We don't know how ChromeDriver internally opens the browser, but we can use methods like get(), findElement(), click() - this is abstraction.

**Abstract Class Usage:**

In my **BasePage** class, I have abstracted common page initialization:

```java
public abstract class BasePage {
    protected WebDriver driver;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Common method for all pages
    protected void waitForPageLoad() {
        // Wait implementation
    }
}
```

All page classes extend BasePage and get the common functionality without knowing the internal implementation details.

**Utility Classes as Abstraction:**

My **utility classes** like WaitUtility, AlertUtility, ActionUtilities provide abstraction:

```java
public class AlertUtility {
    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}
```

Test classes just call `alertUtility.acceptAlert()` without knowing the internal wait and switch logic - this is abstraction.

Similarly, my **ExcelUtility** class abstracts the complexity of Apache POI:

```java
public class ExcelUtility {
    public String getCellData(String sheetName, int row, int col) {
        // Complex Apache POI code hidden here
        return cell.getStringCellValue();
    }
}
```

Test classes simply call `excelUtility.getCellData()` without dealing with complex Excel reading logic."

---

## **Additional OOPs Concepts Used:**

### **5. CONSTRUCTOR**

"I have used constructors in all my Page Object classes:

```java
public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);  // Calling parent constructor
    }
}
```

This constructor initializes the page elements when the page object is created."

---

### **6. THIS and SUPER Keywords**

"I have used **this** keyword to refer to current class instance variables:

```java
public class WaitUtility {
    private WebDriver driver;
    
    public WaitUtility(WebDriver driver) {
        this.driver = driver;  // this.driver refers to instance variable
    }
}
```

I have used **super** keyword to call parent class constructor and methods:

```java
public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);  // Calling parent class constructor
    }
}
```"

---

### **7. ACCESS MODIFIERS**

"I have used different access modifiers based on requirements:

- **public** - For methods that need to be accessed from test classes (enterEmail, clickLogin)
- **private** - For web elements that should not be accessed directly (@FindBy elements)
- **protected** - For variables that should be accessible in child classes (driver in BasePage)
- **default** - For package-level access where needed"

---

## **Real Examples from Framework:**

### **Example 1: Encapsulation in LoginPage**
```
File: src/test/java/PageObjects/LoginPage.java

- Private WebElements: txtEmail, txtPassword, btnLogin
- Public Methods: enterEmail(), enterPassword(), clickLogin()
- Test classes cannot access elements directly
- Only interact through public methods
```

### **Example 2: Inheritance in Test Classes**
```
File: src/test/java/TestCases/TC02_LoginTest.java

- Extends BaseClass
- Inherits: driver, logger, setup(), teardown()
- No need to initialize browser in each test
- Automatic cleanup after test execution
```

### **Example 3: Polymorphism with WebDriver**
```
File: src/test/java/TestBase/BaseClass.java

switch (browser) {
    case "chrome":
        driver = new ChromeDriver();    // WebDriver = ChromeDriver
    case "firefox":
        driver = new FirefoxDriver();   // WebDriver = FirefoxDriver
    case "edge":
        driver = new EdgeDriver();      // WebDriver = EdgeDriver
}

Same WebDriver interface, different implementations
```

### **Example 4: Abstraction in Utilities**
```
File: src/test/java/Utilities/WaitUtility.java

- Hides complex ExpectedConditions logic
- Test classes just call: waitUtility.waitForElementVisible(element)
- Internal implementation hidden from test classes
```

---

## **Benefits of Using OOPs in Framework:**

1. **Code Reusability** - Through inheritance, same code used across multiple tests
2. **Maintainability** - Encapsulation ensures changes in one place don't affect others
3. **Scalability** - Easy to add new pages and tests following same structure
4. **Modularity** - Each class has specific responsibility (Single Responsibility Principle)
5. **Flexibility** - Polymorphism allows using different browser implementations
6. **Reduced Complexity** - Abstraction hides complex logic from test classes
7. **Better Organization** - Clear separation between pages, tests, and utilities

---

## **Summary Statement:**

"So, to summarize, I have used:

1. **Encapsulation** - Private web elements with public methods in Page Objects
2. **Inheritance** - Test classes extend BaseClass, Page classes extend BasePage
3. **Polymorphism** - Method overloading in utilities, method overriding in test classes, WebDriver interface
4. **Abstraction** - Utility classes hide complex logic, BasePage abstracts common functionality

These OOPs principles make my framework modular, reusable, maintainable, and follow industry best practices. The framework structure itself is built on solid OOPs foundations."

---

## **Interview Tips:**

1. **Start with definition** - Briefly explain what the OOPs concept means
2. **Give framework example** - Show exactly where you used it
3. **Show code snippet** - If asked, explain with actual code
4. **Explain benefit** - Tell how it helps the framework
5. **Be confident** - You actually implemented these concepts
6. **Connect concepts** - Show how multiple OOPs concepts work together

---

## **Common Follow-up Questions:**

**Q: Why did you make web elements private?**
A: "To achieve encapsulation and prevent direct access from test classes. This ensures if element locator changes, I only update the page class, not all tests."

**Q: Can you explain the difference between method overloading and overriding?**
A: "Overloading is compile-time polymorphism with same method name but different parameters. Overriding is runtime polymorphism where child class provides specific implementation of parent class method."

**Q: Why use inheritance instead of creating separate classes?**
A: "Inheritance promotes code reusability. Common setup/teardown logic is written once in BaseClass and inherited by all test classes, avoiding code duplication."

**Q: How does abstraction help in your framework?**
A: "Abstraction hides complex implementation details. For example, my ExcelUtility class hides Apache POI complexity, and test classes simply call getCellData() method without knowing internal Excel reading logic."

---

**Framework Version**: 1.0  
**Author**: Ranjeet Kendre  
**Document**: OOPs Concepts Implementation Guide
