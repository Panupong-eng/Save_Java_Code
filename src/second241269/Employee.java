package second241269;
public class Employee {

    private String empId;
    private String name;
    private double salary;

    public Employee(String empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        setSalary(salary);
    }
    public String getEmpId() {
        return this.empId;
    }
    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setSalary(double salary) {
        if (salary >= 15000) {
            this.salary = salary;
        } else {
            System.out.println("Error: เงินเดือนต้องไม่ต่ำกว่า 15,000 บาท");
        }
    }
    public double calculateAnnualBonus() {
        return this.salary * 2;
    }
}