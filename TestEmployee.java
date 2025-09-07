public class TestEmployee {
    public static void main(String[] args) {
        Employee person1 = new FullTimeEmployee("Anutin", 45000);
        Employee person2 = new ContractEmployee("Mairuuu", 186,60);

        person1.showSalary();
        person2.showSalary();

        double total = person1.calculateSalary() + person2.calculateSalary();
        System.out.println("แสดงผลรวทเงินเดือนทั้งหมด: " + total);
    }
}
