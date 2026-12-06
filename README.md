# Lab#3 - FizzBuzz (Java + JUnit TDD)

โครงการนี้เป็นส่วนหนึ่งของวิชา **CP353004 Software Engineering** (ปีการศึกษา 2/2569)

## รายละเอียดโครงการ
พัฒนาโปรแกรม **Fizz Buzz** ด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5** สำหรับทำ Unit Testing

โปรแกรมแสดงผลตัวเลขจำนวนเต็ม `1–100` โดยมีเงื่อนไขดังนี้:
1. ตัวเลขที่เป็นผลคูณของ 3 แสดงคำว่า `Fizz`
2. ตัวเลขที่เป็นผลคูณของ 5 แสดงคำว่า `Buzz`
3. ตัวเลขที่เป็นผลคูณของทั้ง 3 และ 5 แสดงคำว่า `FizzBuzz`
4. ตัวเลขอื่นๆ แสดงเป็นตัวเลขเดิม

## โครงสร้างโฟลเดอร์
- `AboutMyTeam/TeamWorkflow.md` — รายชื่อสมาชิก แบ่งหน้าที่ และขั้นตอนการทำงานร่วมกันของทีม
- `Project/src/` — Source code ภาษา Java
- `Project/test/` — Unit tests ด้วย JUnit 5
- `Project/lib/` — JUnit 5 Console Standalone JAR

## วิธี Compile และรัน Test ผ่าน Git Bash
```bash
javac -d Project/out -cp "Project/lib/junit-platform-console-standalone-1.11.4.jar" Project/src/*.java Project/test/*.java
java -jar Project/lib/junit-platform-console-standalone-1.11.4.jar execute --class-path Project/out --scan-class-path
java -cp Project/out FizzBuzz
```
