// Thaddeus Tagoe | 22487349 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        if (hoursWorked < 0 || hourlyRate < 0) {
            throw new IllegalArgumentException("Hours and hourly rate cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) return hoursWorked * hourlyRate;
        double overtimeHours = hoursWorked - 160;
        return 160 * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
