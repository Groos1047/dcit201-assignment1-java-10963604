# DCIT 201 Assignment 1 Java

Name: Dennis Groos

Student ID: 10963604

Repository link: https://github.com/Groos1047/dcit201-assignment1-java-10963604

## How to run

You need Java 16 or newer. Open a terminal in the folder of the question and run the commands.

Question 1

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Question 2

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Question 3

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Question 4

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 Encapsulation

Output

```
--- Deposits ---
Deposit 8000 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false

--- Withdrawals ---
Withdraw 200 with wrong PIN: false
Withdraw 200 with correct PIN: true
Withdraw -10 (invalid): false
Withdraw 50000 (more than balance): false

--- Transfers ---
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to the same wallet: false

--- Daily limit ---
Withdraw 4000 (over the limit): false
Transfer 4000 (over the limit): false
Withdraw 3800 (exactly the limit): true

--- PIN change ---
Wrong old PIN: false
New PIN too short: false
Valid change: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true

--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits

--- Getters ---
Owner: Ama Mensah
Phone: 0241234567
Masked phone: 024****567
Balance: 3000.0

--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00 | Transactions: 4
Kofi Boateng (020****543): GHS 900.00 | Transactions: 2
```

Why there is no setBalance() and no getPin()

If there was a setBalance() any class could change the money without a PIN or a limit check. The balance should only change when someone deposits, withdraws or transfers. If there was a getPin() any class could read the PIN and use it to take money out.

If balance was public anyone could set it to any amount, even a negative one. The PIN and the daily limit would not matter anymore and the transaction count would be wrong.

## Question 2 Inheritance

Output

```
Vehicle
  Reg: GR-1234-24 | Capacity: 15
  Fare for 20 km: GHS 35.00
Trotro
  Reg: GT-5678-23 | Capacity: 15 | Route: Madina - Accra
  Fare for 20 km: GHS 18.00
Taxi
  Reg: GW-1111-22 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
IntercityBus
  Reg: AS-2222-24 | Capacity: 50 | Company: STC
  Fare for 20 km: GHS 50.00
VipBus
  Reg: GN-3333-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00

Taxi without A/C
  Reg: GW-4444-22 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00

Inherited getters on a VipBus
  GN-5555-25, 32 seats, VIP Jeoun
```

Class hierarchy

```
Vehicle
    Trotro
    Taxi
    IntercityBus
        VipBus
```

Error when I try to override getRegistrationNumber() in Taxi

```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is final in Vehicle. A subclass can use a final method but it cannot change it, so the code does not compile.

## Question 3 Polymorphism

Output

```
--- Staff ---
S001 | Ama Mensah | Salaried | GHS 4500.00
S002 | Kofi Boateng | Hourly | GHS 3500.00
S003 | Esi Owusu | Commission | GHS 3500.00
S004 | Yaw Asante | Intern | GHS 1200.00

Total payroll: GHS 12700.00

--- Bonus for Ama Mensah ---
Default bonus (10%): GHS 450.00
Bonus at 15%: GHS 675.00

--- Descriptions ---
Ama Mensah is on a fixed amount
Kofi Boateng worked 170 hours
Esi Owusu sold GHS 30000.00
Yaw Asante is on a fixed amount

--- Hourly worker with no overtime ---
S005 | Efua Addo | Hourly | GHS 3200.00
```

Compile time and run time polymorphism

The two calculateBonus() methods in Payroll show compile time polymorphism. They have the same name but different parameters, so the compiler knows which one to use.

The calculatePay() and getRole() methods show run time polymorphism. The subclasses override them and Java picks the right one when the program is running.

Each employee prints the correct role because Java looks at the real object and not the type of the array. The array is Employee[] but the object inside can be an Intern, so the getRole() in Intern is the one that runs.

## Question 4 Abstraction

Output

```
Long SMS length: 200 characters

--- Send all ---
SMS to 0241234567: Lab moved to 2pm (GHS 0.05)
SMS to 0209876543: Exam notice. Exam notice. Exam... (GHS 0.10)
SMS FAILED: invalid recipient 12345
Email to ama@st.ug.edu.gh: Your assignment is due on Frid... (GHS 0.00)
Email FAILED: invalid recipient ama.ug
Push to tok_abc12345: New lecture slides uploaded (GHS 0.00)
Push FAILED: invalid recipient tok_1

Total cost: GHS 0.15

--- Schedule all ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

Error when I try new Notification(...) in main

```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

Notification is abstract so it is not complete. It has methods with no code like getCost(). Java only allows us to create objects from the subclasses because they have the code for those methods.

Why Notification is an abstract class and Schedulable is an interface

Notification is an abstract class because all the notifications share the same fields and the same send() method. Schedulable is an interface because it only says what a class can do and it has no shared code. SMS and email can be scheduled but push cannot, so only SMS and email use it.
