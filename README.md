# DCIT 201 – Programming I: Assignment 1

# Agbley Dennis Kwaku
# 22453196  
# https://github.com/denn1s-ux/dcit201-assignment1-java-22453196.git

## run

Open a terminal in the relevant question folder.

Question 1:
```bash
javac *.java
java WalletTest
```

Question 2:
```bash
javac *.java
java VehicleTest
```

Question 3:
```bash
javac *.java
java PayrollTest
```

Question 4:
```bash
javac *.java
java NotificationTest
```

## Question 1 – Encapsulation

The class has no `setBalance()` because balance changes must pass through `deposit()`, `withdraw()` or `transfer()`, where the wallet conditions are checked. It has no `getPin()` because the PIN is confidential and should not be exposed to other classes. If balance were public, any code could change it directly.

## Question 2 – Inheritance

Class hierarchy:
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so `Taxi` cannot override it.

## Question 3 – Polymorphism

Compile-time polymorphism is shown by the overloaded `calculateBonus()` methods: one accepts an `Employee`, while the other accepts an `Employee` and a percentage.

Run-time polymorphism is shown when overridden methods such as `calculatePay()` and `getRole()` are called through an `Employee` reference. The actual object type determines which overridden method runs.

Each employee prints the correct role because `toString()` calls `getRole()` and `calculatePay()`. Java selects the overridden implementation belonging to the actual object at run time, even when the reference type is `Employee`.

## Question 4 – Abstraction

Trying to write `new Notification(...)` causes a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it represents the shared state and behaviour of notifications while requiring each concrete notification type to implement channel-specific methods. `Schedulable` is an interface because it defines a capability that different notification classes can implement. Push notifications do not implement it because they are not schedulable.

## Test output

The output for each question should be copied from the terminal after running the corresponding test class. The exact output depends on the code and Java version used.


## Sample test outputs

### q1-encapsulation
```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal above balance: false
Withdrawal breaking daily limit: false
PIN change: true
Withdrawal with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 4000.00
Dennis Agbley (055****543): GHS 1000.00
```

### q2-inheritance
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
20 km fare: GHS 21.00

Reg: GW-2345-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 60.00

Reg: GT-3456-24 | Capacity: 45 | Company: STC
20 km fare: GHS 80.00

Reg: GV-4567-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 165.00
```

### q3-polymorphism
```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Asantewaa Agbley | Role: Hourly | Pay: GHS 5250.00
ID: ST003 | Name: Stephanie Abrokwah | Role: Commission | Pay: GHS 2750.00
ID: ST004 | Name: Ella Asare | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 14200.00
Default bonus: GHS 500.00
Custom 15% bonus: GHS 750.00
Ama Mensah is on a fixed amount.
Asantewaa Agbley worked 170.0 hours.
Stephanie Abrokwah sold GHS 15000.0.
Ella Asare is on a fixed amount.
```

### q4-abstraction
```text
Channel: SMS | Recipient: 0241234567 | Message: Your lecture starts at 9 AM. | Cost: GHS 0.05
Channel: Email | Recipient: student@example.com | Message: Your registration was successf... | Cost: GHS 0.00
Channel: App push | Recipient: tok_12345678 | Message: You have a new announcement. | Cost: GHS 0.00
Failed: invalid recipient for SMS.
Channel: SMS | Recipient: 0559876543 | Message: This is a long SMS message use... | Cost: GHS 0.10
Total valid notification cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-25 09:00.
Email to student@example.com scheduled for 2026-12-25 09:00.
SMS to 0559876543 scheduled for 2026-12-25 09:00.
```

## AI tool statement

AI assistance was used to explain the Java solutions, review the requirements, and prepare the README. 
