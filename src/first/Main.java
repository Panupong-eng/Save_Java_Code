package first;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final double SOCIAL_SECURITY_RATE = 0.05;
        final double TAX_RATE = 0.07;
        final int PERM_READ = 1;
        final int PERM_WRITE = 2;
        final int PERM_EXEC = 4;

        Scanner sc = new Scanner(System.in);
        System.out.print("ชื่อพนักงาน: ");
        String name = sc.nextLine();
        System.out.print("เงินเดือนประจำ: ");
        double baseSalary = sc.nextDouble();
        System.out.print("ชั่วโมง OT: ");
        int otHours = sc.nextInt();
        System.out.print("อัตราค่า OT ต่อชั่วโมง: ");
        double otRate = sc.nextDouble();
        System.out.print("รหัสสิทธิ์ (1=Read, 2=Write, 4=Exec รวมกันได้ เช่น 3): ");
        int permission = sc.nextInt();

        double otIncome = otHours * otRate;
        double grossIncome = baseSalary + otIncome;
        double socialSecurity = grossIncome * SOCIAL_SECURITY_RATE;
        double tax = grossIncome * TAX_RATE;
        double netIncome = grossIncome - socialSecurity - tax;
        int netIncomeInt = (int) netIncome;

        boolean canWrite = (permission & PERM_WRITE) == PERM_WRITE;

        System.out.println("\n--- สรุปข้อมูลพนักงาน ---");
        System.out.printf("ชื่อพนักงาน: %s\n", name);
        System.out.printf("เงินเดือนประจำ: %.2f บาท\n", baseSalary);
        System.out.printf("รายได้ OT รวม: %.2f บาท\n", otIncome);
        System.out.printf("รายได้รวม : %.2f บาท\n", grossIncome);
        System.out.printf("หักประกันสังคม (5%%): %.2f บาท\n", socialSecurity);
        System.out.printf("หักภาษีเงินได้ (7%%): %.2f บาท\n", tax);
        System.out.printf("รายได้สุทธิ : %.2f บาท\n", netIncome);
        System.out.printf("รายได้สุทธิ : %d บาท\n", netIncomeInt);
        System.out.printf("มีสิทธิ์แก้ไขข้อมูล (PERM_WRITE): %b\n", canWrite);

        sc.close();
    }
}