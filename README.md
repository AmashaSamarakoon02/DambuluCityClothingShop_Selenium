

https://github.com/user-attachments/assets/c9f738c5-dded-438c-ad4f-7fd15c40a482

# Dambulu City Clothing Shop — Java Selenium TestNG Suite

Automated end-to-end UI regression test suite built with **Java 17**, **Selenium WebDriver 4.27**, **TestNG 7.11**, and **Maven** to validate core storefront interactions, UI components, navigation links, and form workflows on the [Dambulu City Clothing Shop](https://dambulu-city-clothing-shop.vercel.app) e-commerce web application.

---

## Tech Stack & Tools
* **Language:** Java 17
* **Automation Framework:** Selenium WebDriver 4.27
* **Test Runner:** TestNG 7.11
* **Build & Dependency Management:** Apache Maven
* **Browser:** Google Chrome (ChromeDriver)
* **Version Control:** Git & GitHub

---

## Test Coverage (6 Test Classes / 7 Test Methods)

| Test Class | Test Methods | Scope & Verification |
| :--- | :---: | :--- |
| `AlertTest` | 1 | Validates browser alert popups, confirmation dialogs, and alert message text. |
| `ShopButtonTest` | 1 | Verifies button states, clickability, element geometry, and CSS styling properties. |
| `ShopDropDownTest` | 1 | Tests catalog sorting and category dropdown selections and option ordering. |
| `ShopLinkTest` | 2 | Checks internal/external navigation links and detects broken HTTP links (`404`/`500`). |
| `ShopRadio_CheckBoxTest` | 1 | Verifies product availability checkboxes, size/colour filters, and selection states. |
| `ShopTextBoxTest` | 1 | Validates search bar, login/registration inputs, and form submission behavior. |

---

## Project Structure

```text
DambuluCityClothingShop_Selenium/
├── src/
│   └── test/
│       └── java/
│           └── ... (AlertTest, ShopButtonTest, ShopDropDownTest, ShopLinkTest, ShopRadio_CheckBoxTest, ShopTextBoxTest)
├── pom.xml
├── testng.xml
└── README.md
