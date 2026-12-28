// Thaddeus Tagoe | 22487349 | Question 2
import java.util.Locale;

public class VehicleTest {
    private static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
    }

    public static void main(String[] args) {
        IntercityBus intercity = new IntercityBus("GN-8010-24", 45, 15, "Coastal Lines");
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 12, 5),
            new Trotro("GR-1234-24", 15, 4, "Legon to Madina"),
            new Taxi("GT-4421-24", 10, true),
            intercity,
            new VipBus("GW-9020-24", 40, 20, "Coastal Lines", true)
        };
        double[] expected = {35, 20, 48, 45, 75};
        String[] details = {
            "Reg: GR-1000-24 | Capacity: 12",
            "Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Madina",
            "Reg: GT-4421-24 | Capacity: 4 | A/C: yes",
            "Reg: GN-8010-24 | Capacity: 45 | Company: Coastal Lines",
            "Reg: GW-9020-24 | Capacity: 40 | Company: Coastal Lines | Wi-Fi: yes"
        };
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle vehicle = vehicles[i];
            double fare = vehicle.calculateFare(20);
            check(Math.abs(fare - expected[i]) < 0.000001, "Wrong fare: " + vehicle.getRegistrationNumber());
            check(vehicle.getDetails().equals(details[i]), "Wrong details: " + vehicle.getRegistrationNumber());
            System.out.printf(Locale.ROOT, "%s | 20 km: GHS %.2f%n", vehicle.getDetails(), fare);
        }
        Taxi plainTaxi = new Taxi("GT-4422-24", 10, false);
        VipBus noWifi = new VipBus("GW-9021-24", 40, 20, "Coastal Lines", false);
        check(plainTaxi.getCapacity() == 4 && plainTaxi.getRegistrationNumber().equals("GT-4422-24"), "Taxi getters");
        check(plainTaxi.calculateFare(20) == 40 && plainTaxi.getDetails().endsWith("A/C: no"), "Taxi without A/C");
        check(noWifi.calculateFare(20) == 75 && noWifi.getDetails().endsWith("Wi-Fi: no"), "Bus without Wi-Fi");
        check(intercity.getCompany().equals("Coastal Lines") && intercity.calculateFare(0) == 15, "Inherited bus fare");
        System.out.println("OK: getters, zero distance, taxi without A/C and bus without Wi-Fi");
    }
}
