import java.util.Scanner;
/**
 * โปรแกรมใบเสร็จร้านกาแฟ
 */
public class SmartCoffeeReceipt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // รับข้อมูลลูกค้า
        System.out.print("Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Coffee Menu: ");
        String menu = sc.nextLine();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        System.out.print("Price per Cup: ");
        double price = sc.nextDouble();
        System.out.print("Is Member (true/false): ");
        boolean isMember = sc.nextBoolean();
        /* คำนวณเงิน */
        double subtotal = qty * price;
        double discount = isMember ? (subtotal * 0.10) : 0.0;
        double afterDiscount = subtotal - discount;
        double vat = afterDiscount * 0.07;
        double grandTotal = afterDiscount + vat;
        System.out.println("\n--- Smart Coffee Receipt ---");
        System.out.printf("Customer       : %s%n", name);
        System.out.printf("Menu           : %s%n", menu);
        System.out.printf("Quantity       : %d%n", qty);
        System.out.printf("Price/Cup      : %.2f%n", price);
        System.out.printf("Member         : %b%n", isMember);
        System.out.println("----------------------------");
        System.out.printf("Subtotal       : %.2f%n", subtotal);
        System.out.printf("Discount (10%%) : %.2f%n", discount);
        System.out.printf("After Discount : %.2f%n", afterDiscount);
        System.out.printf("VAT (7%%)       : %.2f%n", vat);
        System.out.printf("Grand Total    : %.2f%n", grandTotal);
        System.out.println("----------------------------");
    }
}