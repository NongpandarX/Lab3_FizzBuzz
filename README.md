# Lab3 FizzBuzz

งานกลุ่มกิจกรรม 3.3 วิชา CP353004 Software Engineering (2/2569)

## รายละเอียดงาน
เขียนโปรแกรม FizzBuzz ด้วยภาษา Java แบบ TDD และใช้ JUnit ทำ Unit Test โดยแสดงตัวเลข 1-100 ตามเงื่อนไขดังนี้
- หาร 3 ลงตัว แสดง `Fizz`
- หาร 5 ลงตัว แสดง `Buzz`
- หารทั้ง 3 และ 5 ลงตัว แสดง `FizzBuzz`
- เลขอื่นๆ แสดงเป็นตัวเลขเดิม

## โครงสร้างโฟลเดอร์
- `AboutMyTeam/TeamWorkflow.md` : รายชื่อสมาชิกและการแบ่งงานของกลุ่ม
- `Project/src/` : ไฟล์โค้ด Java (แต่ละคนแยกทำคลาสตามหน้าที่ แล้วค่อยรวมใน `main`)
- `Project/test/` : ไฟล์ Unit Test (JUnit 5)
- `Project/lib/` : ไฟล์ jar ของ JUnit 5

## วิธีรัน
```bash
javac -d Project/out -cp "Project/lib/junit-platform-console-standalone-1.11.4.jar" Project/src/*.java Project/test/*.java
java -jar Project/lib/junit-platform-console-standalone-1.11.4.jar execute --class-path Project/out --scan-class-path
java -cp Project/out FizzBuzz
```
