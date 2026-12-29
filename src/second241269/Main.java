package second241269;

public class Main {
    public static void main(String[] args) {
        // สร้างออบเจกต์พนักงาน 2 คน
        Employee emp1 = new Employee("E001", "Somchai Jaidee", 25000);
        Employee emp2 = new Employee("E002", "Suda Rakdee", 18000);

        // ทดสอบเรียกใช้ Setter (แก้เงินเดือน และลองใส่ค่าที่ต่ำกว่า 15,000)
        emp1.setSalary(30000);
        System.out.println("ทดสอบใส่เงินเดือนต่ำกว่า 15,000 ให้ " + emp2.getName() + ":");
        emp2.setSalary(12000); // จะขึ้นแจ้งเตือน Error และไม่เปลี่ยนค่าเงินเดือน

        System.out.println("\n--- ข้อมูลพนักงาน ---");
        // แสดงข้อมูลพนักงานคนที่ 1 ด้วย Getter และ Method คำนวณโบนัส
        System.out.println("ID: " + emp1.getEmpId());
        System.out.println("Name: " + emp1.getName());
        System.out.println("Salary: " + emp1.getSalary() + " บาท");
        System.out.println("Annual Bonus: " + emp1.calculateAnnualBonus() + " บาท");

        System.out.println("--------------------");
        // แสดงข้อมูลพนักงานคนที่ 2
        System.out.println("ID: " + emp2.getEmpId());
        System.out.println("Name: " + emp2.getName());
        System.out.println("Salary: " + emp2.getSalary() + " บาท");
        System.out.println("Annual Bonus: " + emp2.calculateAnnualBonus() + " บาท");
    }
}