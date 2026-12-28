// Thaddeus Tagoe | 22487349 | Question 3
import java.util.Locale;

public class PayrollTest {
    private static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S01", 4200),
            new HourlyEmployee("Nii Odoi", "H02", 25, 170),
            new CommissionEmployee("Esi Sarpong", "C03", 1800, 12000, 0.05),
            new Intern("Kojo Tetteh", "I04")
        };
        String[] roles = {"Salaried", "Hourly", "Commission", "Intern"};
        double[] pay = {4200, 4375, 2400, 1200};
        for (int i = 0; i < staff.length; i++) {
            Employee e = staff[i];
            check(e.getRole().equals(roles[i]) && e.calculatePay() == pay[i], "Role or pay: " + e.getStaffId());
            String expected = String.format(Locale.ROOT, "%s | %s | %s | GHS %.2f", e.getStaffId(), e.getName(), roles[i], pay[i]);
            check(e.toString().equals(expected), "Printed role or pay: " + e.getStaffId());
            System.out.println(e);
        }
        double total = Payroll.totalPayroll(staff);
        double normalBonus = Payroll.calculateBonus(staff[1]);
        double otherBonus = Payroll.calculateBonus(staff[1], 8);
        check(total == 12175 && normalBonus == 437.5 && otherBonus == 350, "Payroll or bonus");
        System.out.printf(Locale.ROOT, "Total payroll: GHS %.2f%n", total);
        System.out.printf(Locale.ROOT, "Nii's 10%% bonus: GHS %.2f%n", normalBonus);
        System.out.printf(Locale.ROOT, "Nii's 8%% bonus: GHS %.2f%n", otherBonus);
        String[] descriptions = {"Abena Owusu is on a fixed amount.", "Nii Odoi worked 170.0 hours.",
                "Esi Sarpong sold GHS 12000.00.", "Kojo Tetteh is on a fixed amount."};
        for (int i = 0; i < staff.length; i++) {
            String note = Payroll.describe(staff[i]);
            check(note.equals(descriptions[i]), "Description: " + staff[i].getStaffId());
            System.out.println(note);
        }
        check(new HourlyEmployee("Test", "T1", 25, 80).calculatePay() == 2000, "Normal hours");
        check(new HourlyEmployee("Test", "T2", 25, 160).calculatePay() == 4000, "Exactly 160 hours");
        check(new HourlyEmployee("Test", "T3", 25, 160.5).calculatePay() == 4018.75, "Half an hour of overtime");
        check(Payroll.totalPayroll(new Employee[0]) == 0, "Empty payroll");
        System.out.println("OK: 80, 160 and 160.5 hours; empty payroll");
        try {
            new HourlyEmployee("Test", "T4", 25, -1);
            throw new AssertionError("Negative hours accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught negative hours: " + e.getMessage());
        }
    }
}
