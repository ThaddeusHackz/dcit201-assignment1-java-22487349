# DCIT 201: Programming I

University of Ghana, Department of Computer Science  
Assignment 1: Object-Oriented Programming Principles in Java  
First Semester, 2026/2027 Academic Year

**Name:** Thaddeus Tagoe  
**Student ID:** 22487349  
**Public repository:** [ThaddeusHackz/dcit201-assignment1-java-22487349](https://github.com/ThaddeusHackz/dcit201-assignment1-java-22487349)

Use JDK 17 or later. Start each command block below from the repository root. If you use one terminal for all four, type `cd ..` after each test to return to the root. No libraries or package statements are needed. The output below was recorded with OpenJDK 21. Each test throws an `AssertionError` if a check fails, without needing the `-ea` option.

## Q1: Encapsulation (Mobile Money Wallet)

```sh
cd q1-encapsulation
javac *.java
java WalletTest
```

`getBalance()` lets someone see the result of a transaction without giving them permission to change it. A `setBalance()` method or a public `balance` field would let someone turn GHS 0 into GHS 800 without a deposit. They could also lower the balance without a PIN check, a transaction record or a daily-limit check. There is no `getPin()`: callers can ask the wallet to check a PIN, but they do not need to see the stored PIN.

Ama withdraws 1200 and transfers 800. That leaves exactly 3000 of her daily allowance, even though she still has 6000 in the wallet. The transfer calls `withdraw` and then `deposit`, so it is counted once on each wallet, not twice on Ama's. On a new calendar day the next withdrawal starts with a fresh allowance.

**WalletTest output**

```text
OK: new wallet starts empty
OK: name, phone and mask
OK: deposit 8000
OK: reject zero and negative deposits
OK: reject wrong PIN
OK: reject zero and negative withdrawals
OK: withdraw 1200
OK: transfer 800
OK: transfer recorded once per wallet
OK: reject null receiver and self-transfer
OK: reject transfer with wrong PIN
OK: reject 801 from a balance of 800
OK: reject 3001 after 2000 went out today
OK: reject incorrect old PIN and invalid new PIN
OK: change PIN and reject the old one
OK: new PIN works up to exactly 5000 today
OK: reject one more cedi today
OK: final balances and counts
Caught invalid phone: Phone number must be 10 digits starting with 0.
Caught short phone: Phone number must be 10 digits starting with 0.
Caught short PIN: PIN must be exactly 4 digits.
OK: formatted wallet
Ama Mensah (024****567): GHS 3000.00
Kofi Adu (020****543): GHS 800.00
```

## Q2: Inheritance (Transport Fares)

```sh
cd q2-inheritance
javac *.java
java VehicleTest
```

```text
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

`IntercityBus` inherits its fare unchanged. At 20 km, a bus with a base fare of 15 costs `15 + 1.50 * 20 = 45`. A VIP bus with a base fare of 20 first gets `20 + 1.50 * 20 = 50` from its parent, then multiplies by 1.5 to get 75.

**VehicleTest output**

```text
Reg: GR-1000-24 | Capacity: 12 | 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Madina | 20 km: GHS 20.00
Reg: GT-4421-24 | Capacity: 4 | A/C: yes | 20 km: GHS 48.00
Reg: GN-8010-24 | Capacity: 45 | Company: Coastal Lines | 20 km: GHS 45.00
Reg: GW-9020-24 | Capacity: 40 | Company: Coastal Lines | Wi-Fi: yes | 20 km: GHS 75.00
OK: getters, zero distance, taxi without A/C and bus without Wi-Fi
```

**Compiler experiment:** Adding an override of `getRegistrationNumber()` to a temporary copy of `Taxi` gave this error:

```text
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "different"; }
                  ^
  overridden method is final
1 error
```

`public` lets a taxi call the inherited getter. `final` prevents a taxi from replacing that getter with one that reports a different registration number. The final field fixes the stored value; the final method fixes how it is read.

## Q3: Polymorphism (Staff Payroll)

```sh
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Compile-time polymorphism:** `Payroll.calculateBonus(staff[1])` selects the one-argument overload. `Payroll.calculateBonus(staff[1], 8)` selects the two-argument overload. The compiler knows which signature fits before the program runs. Here `8` means 8 percent; the commission rate `0.05` means 5 percent of sales.

**Run-time polymorphism:** An `Employee[]` holds references, not copies of employees converted into the base class. When the inherited `toString()` calls `getRole()` and `calculatePay()`, Java uses the actual object to choose the methods. For Nii it picks the hourly overrides and pays `160 * 25 + 10 * 25 * 1.5 = 4375`. For Kojo it picks the intern role and the inherited pay method, which returns the stipend passed to `super`.

**PayrollTest output**

```text
S01 | Abena Owusu | Salaried | GHS 4200.00
H02 | Nii Odoi | Hourly | GHS 4375.00
C03 | Esi Sarpong | Commission | GHS 2400.00
I04 | Kojo Tetteh | Intern | GHS 1200.00
Total payroll: GHS 12175.00
Nii's 10% bonus: GHS 437.50
Nii's 8% bonus: GHS 350.00
Abena Owusu is on a fixed amount.
Nii Odoi worked 170.0 hours.
Esi Sarpong sold GHS 12000.00.
Kojo Tetteh is on a fixed amount.
OK: 80, 160 and 160.5 hours; empty payroll
Caught negative hours: Hours and hourly rate cannot be negative.
```

## Q4: Abstraction (Student Notification Service)

```sh
cd q4-abstraction
javac *.java
java NotificationTest
```

`Notification` is an abstract class because all notices store a recipient and message and follow the same steps in `send()`. A general notice does not know its channel, validation rule or cost. Concrete classes supply those parts. The `final` send method checks the recipient before formatting the preview. These examples print messages; they do not contact any real phone or email service.

`Schedulable` is an interface because scheduling is an optional ability, not something every notification shares. Both SMS and email promise a `schedule` method. Push does not, so `scheduleAll` skips it even when the token is valid.

**NotificationTest output**

```text
OK: recipient rules, 30/31 character previews and SMS billing boundaries
SMS to 0241234567: Room 4 is open. | GHS 0.05
Email to level200@example.org: Check the lab timetable. | GHS 0.00
Push to tok_12345678: Your seat is ready. | GHS 0.00
Failed SMS: invalid recipient (12345).
Failed Email: invalid recipient (lab.team@campus).
Failed Push: invalid recipient (tok_1234567).
SMS to 0209876543: The programming lab starts at ... | GHS 0.10
Total cost: GHS 0.15
Scheduling valid SMS and email:
Scheduled SMS for 0241234567 at 2027-01-12 09:00
Scheduled Email for level200@example.org at 2027-01-12 09:00
Scheduled SMS for 0209876543 at 2027-01-12 09:00
```

**Compiler experiment:** Adding `new Notification(...)` to `main` in a temporary copy of `NotificationTest` gave this error:

```text
NotificationTest.java:14: error: Notification is abstract; cannot be instantiated
        new Notification("level200@example.org", "Lab notice.");
        ^
1 error
```

The base class still has methods with no implementation. Java allows a variable of type `Notification`, but the object assigned to it must be concrete, for example a `PushNotification`.

## AI use

I used an AI assistant to set up the repository, write and test the Java programs, and prepare this README.
