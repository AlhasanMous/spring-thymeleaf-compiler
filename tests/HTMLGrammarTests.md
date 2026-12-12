# HTML and Thymeleaf Grammar Tests

This document contains test cases for validating the HTML and Thymeleaf grammar implemented using ANTLR4.

Each test case includes an input example and the expected result.

---

## 1. Valid Test Cases

### CASE 01 – Basic HTML Document
**Input:**
```html
<!DOCTYPE html>
<html>
    <head></head>
    <body></body>
</html>
```
**Expected Result:** PASS

### CASE 02 – Simple Text Content
**Input:**
```html
<html>
    <body>Hello World</body>
</html>
```
**Expected Result:** PASS

### CASE 03 – Nested HTML Elements
**Input:**
```html
<div>
    <p>
        <span>Hello</span>
    </p>
</div>
```
**Expected Result:** PASS

### CASE 04 – HTML Attributes
**Input:**
```html
<input type="text" id="username" placeholder="Enter name">
```
**Expected Result:** PASS

### CASE 05 – Single Quoted Attributes
**Input:**
```html
<div class='container' id='main'></div>
```
**Expected Result:** PASS

### CASE 06 – Unquoted Attribute Values
**Input:**
```html
<div id=container></div>
```
**Expected Result:** PASS

### CASE 07 – Self-Closing Elements
**Input:**
```html
<div>
    <img src="image.png"/>
    <br/>
    <input type="text"/>
</div>
```
**Expected Result:** PASS

### CASE 08 – HTML Comments
**Input:**
```html
<!-- This is a comment -->
<div>Hello</div>
```
**Expected Result:** PASS

### CASE 09 – Thymeleaf Attributes
**Input:**
```html
<div th:text="${message}"></div>
```
**Expected Result:** PASS

### CASE 10 – Valid th:each Attribute
**Input:**
```html
<ul>
    <li th:each="item : ${items}" th:text="${item}"></li>
</ul>
```
**Expected Result:** PASS

### CASE 11 – Void Elements
**Input:**
```html
<div>
    <br>
    <hr>
    <img src="photo.png">
    <input type="text">
</div>
```
**Expected Result:** PASS

### CASE 12 – Mixed HTML and Thymeleaf
**Input:**
```html
<html>
    <body>
        <h1 th:text="${title}"></h1>
        <ul>
            <li th:each="product : ${products}"
                th:text="${product.name}"></li>
        </ul>
    </body>
</html>
```
**Expected Result:** PASS

### CASE 13 – Case-Insensitive Closing Tags
**Input:**
```html
<DIV>
    <p>Hello</P>
</div>
```
**Expected Result:** PASS

---

## 2. Invalid Test Cases

### CASE 14 – Mismatched Closing Tags
**Input:**
```html
<div>
    <p>Hello</div>
</p>
```
**Expected Result:** FAIL

### CASE 15 – Missing Closing Tag
**Input:**
```html
<div>
    <p>Hello</p>
```
**Expected Result:** FAIL

### CASE 16 – Invalid th:each Expression
**Input:**
```html
<div th:each="item"></div>
```
**Expected Result:** FAIL

### CASE 17 – Missing Attribute Value
**Input:**
```html
<input type=>
```
**Expected Result:** FAIL

### CASE 18 – Invalid Tag Structure
**Input:**
```html
<div
```
**Expected Result:** FAIL

---

## 3. Test Summary

| Category | Number of Tests |
|---|---:|
| Valid Test Cases | 13 |
| Invalid Test Cases | 5 |
| Total | 18 |

**Note:** These test cases are designed to verify HTML structure, nested elements, attributes, self-closing elements, comments, Thymeleaf attributes, and basic syntax error detection.