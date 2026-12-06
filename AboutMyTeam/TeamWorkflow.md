# Team Workflow & Member Responsibilities

## 1. สมาชิกในทีมและการแบ่งหน้าที่ (3 คน)

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | ชื่อ Branch | หน้าที่รับผิดชอบ (TDD: เขียน Test + Code ใน `Project/`) |
| :---: | :--- | :--- | :--- | :--- |
| 1 | ธนันชัย พันธราช | 673380042-8 | `Thananchai_0428` | ตั้งต้น Team Repo, `README.md`, `AboutMyTeam/TeamWorkflow.md`, โครงสร้าง `Project/`, เงื่อนไขเลขปกติ & `Fizz` (หาร 3 ลงตัว) และฟังก์ชันแสดงผล `1–100` |
| 2 | พีรพัฒน์ ป้องกันยา | *(รอกรอกรหัสนักศึกษา)* | `Peeraphat_XXXX` | เงื่อนไข `Buzz` (หาร 5 ลงตัว) และเขียน Unit Test ทดสอบกรณีหาร 5 ลงตัว |
| 3 | ณัฐพงศ์ กรธนกิจ | *(รอกรอกรหัสนักศึกษา)* | `Natthaphong_XXXX` | เงื่อนไข `FizzBuzz` (หารทั้ง 3 และ 5 ลงตัว), เขียน Unit Test ทดสอบกรณีหาร 3 และ 5 ลงตัว และตรวจผล `1–100` |

## 2. กระบวนการทำงานร่วมกันของทีม (ตามขั้นตอนปฏิบัติการ)

1. **Setup Team Repository (`main` branch)** *(ข้อ 1–6)*:
   - ธนันชัยสร้าง Team Repository, เพิ่มสมาชิกทุกคนเป็น Collaborators, เพิ่มคำอธิบายโครงการใน `README.md`, สร้างโฟลเดอร์ `AboutMyTeam` และ `Project`, สร้าง `AboutMyTeam/TeamWorkflow.md` และ Commit ด้วยข้อความ `"Created TeamWorkflow.md"`
2. **Clone & Create Personal Branch** *(ข้อ 7–8)*:
   - สมาชิกแต่ละคนดึงงานไปทำที่เครื่องของตนเอง (`git clone`) และสร้าง Branch ส่วนตัวตามรูปแบบ `ชื่อจริง_รหัส4ตัวท้าย`
3. **Develop with TDD บน Branch ของตนเอง แล้ว Merge เข้า `main`** *(ข้อ 9)*:
   - ทำงานบน Branch ของตนเองเท่านั้น โดยรวม Source code และ JUnit Test ไว้ในโฟลเดอร์ `Project/`
   - ทำตามกระบวนการ **TDD (Red → Green → Refactor)**: เขียน Test ให้ Fail ก่อน → เขียนโค้ดให้ผ่าน Test → ปรับปรุงโค้ดและรัน Test ยืนยันว่าผ่านครบทั้งหมด
   - เมื่อมั่นใจว่างานถูกต้องแล้ว ดึง `main` ล่าสุด (`git pull origin main`) และ Merge งานใน `Project/` เข้าสู่ `main` (เรียงลำดับ: ธนันชัย → พีรพัฒน์ → ณัฐพงศ์)
   - หากเกิด Merge Conflict ให้ดำเนินการแก้ไขร่วมกันในทีมและรัน Test ยืนยันก่อน Commit และ Push ขึ้น `main`
4. **สร้าง `About_Author.md` บน Branch ของตนเอง และ Push** *(ข้อ 10–11)*:
   - หลังจาก Merge งานโค้ดเรียบร้อยแล้ว สมาชิกแต่ละคนสลับกลับมาที่ Branch ของตนเอง (`git checkout <ชื่อ Branch ตัวเอง>`)
   - สร้างไฟล์ `About_Author.md` โดยคัดลอกข้อมูลจาก `Startfile.txt` (กิจกรรม 3.1) มาใส่
   - ตรวจสอบความถูกต้อง Commit งานใน Local repository และ Push Branch ของตนเองขึ้น Team Repository (`git push origin <ชื่อ Branch ตัวเอง>`)
