# Lab 10.2 - Unit Testing

## Зорилго
- Unit testing-ийн үндсийг ойлгох
- Test case бичих
- Assert statements ашиглах

## Файлууд

### Calculator.java
Энгийн тооны машин класс:
- add() - нэмэх
- subtract() - хасах
- multiply() - үржих
- divide() - хуваах
- isEven() - тэгш эсэх шалгах

### SimpleTestRunner.java
JUnit-гүйгээр тест хийх энгийн програм.
16 тест бүгд амжилттай ажиллана.

### CalculatorTest.java
JUnit ашигласан тест класс (JUnit суулгасан бол ажиллана).

## Ажиллуулах
```bash
javac Calculator.java SimpleTestRunner.java
java SimpleTestRunner
```

## Гаралт
Бүх 16 тест амжилттай:
```
=== Results ===
Passed: 16
Failed: 0
Total: 16
```

## JUnit ашиглах бол
1. JUnit.jar файлыг татаж ав
2. CLASSPATH-д нэм
3. `javac -cp junit.jar CalculatorTest.java`
4. `java -cp .:junit.jar org.junit.runner.JUnitCore CalculatorTest`