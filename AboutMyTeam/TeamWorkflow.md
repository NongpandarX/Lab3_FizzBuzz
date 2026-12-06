# Team Workflow & Member Responsibilities

## 1. สมาชิกในทีมและการแบ่งหน้าที่ (3 คน)

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | ชื่อ Branch | หน้าที่รับผิดชอบ (TDD: เขียน Test + Code) |
| :---: | :--- | :--- | :--- | :--- |
| 1 | ธนันชัย พันธราช | 673380042-8 | `Thananchai_0428` | ตั้งต้น Team Repo, โครงสร้างโปรเจกต์, เงื่อนไขเลขปกติ & `Fizz` (หาร 3 ลงตัว) และฟังก์ชันแสดงผล `1–100` |
| 2 | พีรพัฒน์ ป้องกันยา | *(รอกรอกรหัสนักศึกษา)* | `Peeraphat_XXXX` | เงื่อนไข `Buzz` (หาร 5 ลงตัว) และเขียน Unit Test ทดสอบกรณีหาร 5 ลงตัว |
| 3 | ณัฐพงศ์ กรธนกิจ | *(รอกรอกรหัสนักศึกษา)* | `Natthaphong_XXXX` | เงื่อนไข `FizzBuzz` (หารทั้ง 3 และ 5 ลงตัว), เขียน Unit Test ทดสอบกรณีหาร 3 และ 5 ลงตัว และตรวจผล `1–100` |

## 2. กระบวนการทำงานร่วมกันของทีม (Git Workflow)

1. **Setup (`main` branch)**: ธนันชัยสร้าง Repository, เพิ่ม Collaborators, เขียน `README.md` และ `AboutMyTeam/TeamWorkflow.md` และวางโครงโฟลเดอร์ `Project/` บน `main`
2. **Clone & Create Branch**: สมาชิกแต่ละคนดึงงานลงเครื่อง (`git clone`) และสร้าง Branch ส่วนตัวตามรูปแบบ `ชื่อจริง_รหัส4ตัวท้าย`
3. **Develop with TDD (Red → Green → Refactor)** บน Branch ของตนเองเท่านั้น:
   - **Red**: เขียน JUnit Test ใน `Project/test/FizzBuzzTest.java` สำหรับส่วนที่รับผิดชอบก่อน แล้วรันให้เห็นว่า Fail
   - **Green**: เขียนโค้ดใน `Project/src/FizzBuzz.java` ให้ผ่าน Test
   - **Refactor**: ปรับปรุงโค้ดให้สะอาด รัน Test ซ้ำจนผ่านทั้งหมด แล้ว Commit เป็นระยะ
4. **Add Author Profile**: สมาชิกแต่ละคนสร้างไฟล์ `About_Author.md` บน Branch ของตนเอง โดยคัดลอกข้อมูลจาก `Startfile.txt` (กิจกรรม 3.1)
5. **Merge & Conflict Resolution**:
   - สลับกัน Merge เข้า `main` ทีละคน (ธนันชัย → พีรพัฒน์ → ณัฐพงศ์) โดย `git pull origin main` ก่อนทุกครั้ง
   - หากเกิด Merge Conflict (เช่น ใน `FizzBuzz.java`, `FizzBuzzTest.java` หรือ `About_Author.md`) ให้ตรวจสอบและรวมโค้ด/ข้อมูลของทุกคนร่วมกัน รัน JUnit Test ยืนยันว่าผ่าน 100% ก่อน Commit และ Push ขึ้น `main`
