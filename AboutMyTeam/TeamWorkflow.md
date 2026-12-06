# Team Workflow

## สมาชิกในกลุ่ม
1. ธนันชัย พันธราช (673380042-8) - Branch: `Thananchai_0428`
   - สร้าง repo ของกลุ่ม ทำ `README.md`, `TeamWorkflow.md` และโครงสร้างโฟลเดอร์ `Project/`
   - ทำคลาส `Fizz.java` และ `FizzTest.java` สำหรับเงื่อนไขหาร 3 ลงตัว (Fizz) และเลขปกติ
2. พีรพัฒน์ ป้องกันยา (673380053-3) - Branch: `Peeraphat_0533`
   - ทำคลาส `Buzz.java` และ `BuzzTest.java` สำหรับเงื่อนไขหาร 5 ลงตัว (Buzz)
3. ณัฐพงศ์ กรธนกิจ (673380038-9) - Branch: `Nattapong_0389`
   - ทำเงื่อนไขหารทั้ง 3 และ 5 ลงตัว (FizzBuzz), เขียน test และรวมผลแสดง 1-100

## ขั้นตอนการทำงานของกลุ่ม
1. สร้าง Repository ของทีมบน GitHub และเพิ่มสมาชิกทุกคนเป็น Collaborators
2. สร้างโฟลเดอร์ `AboutMyTeam` และ `Project` ไว้บน `main` พร้อมไฟล์ `README.md` และ `TeamWorkflow.md`
3. สมาชิกแต่ละคน clone งานลงเครื่องตัวเอง แล้วสร้าง branch ส่วนตัวตามรูปแบบ `ชื่อจริง_รหัส4ตัวท้าย`
4. แยกกันทำคลาสตามหน้าที่ใน branch ของตัวเองโดยใช้ TDD (เขียน JUnit test ก่อน แล้วค่อยเขียนโค้ดใน `Project/` ให้ test ผ่าน)
5. เมื่อรัน test ผ่านเรียบร้อยแล้ว ค่อย merge งานของแต่ละคนเข้า `main` เพื่อรวมเป็นโปรแกรม FizzBuzz สมบูรณ์ ถ้ามี conflict ให้ช่วยกันแก้แล้วรัน test เช็คอีกครั้ง
6. กลับมาที่ branch ของตัวเอง สร้างไฟล์ `About_Author.md` โดยก๊อปข้อมูลจาก `Startfile.txt` ในกิจกรรม 3.1 มาใส่ จากนั้น commit และ push ขึ้น GitHub
