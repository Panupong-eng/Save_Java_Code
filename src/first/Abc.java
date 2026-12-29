import java.util.Scanner; // 1. นำเข้าคลาส Scanner

public class Abc {
    public static void main(String[] args) {
        // 2. สร้างวัตถุ (Object) Scanner สำหรับรับค่าจาก System.in (คีย์บอร์ด)
        Scanner input = new Scanner(System.in);

        System.out.print("กรอกชื่อของคุณ: ");
        String name = input.nextLine(); // 3. รับข้อความทั้งบรรทัด

        System.out.print("กรอกอายุของคุณ: ");
        int age = input.nextInt(); // 4. รับค่าจำนวนเต็ม

        System.out.printf("สวัสดี %s คุณมีอายุ %d ปี%n", name, age);

        input.close(); // 5. ปิดวัตถุ Scanner เมื่อใช้งานเสร็จสิ้น
    }
}