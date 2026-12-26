# dcit201-assignment1-java-22465453

## DCIT 201 Assignment 1 (java)

### Name : Benn Clark Bentil

### Student ID : 22465453

### https://github.com/Clark007-dev/dcit201-assignment1-java-22465453

### AI use:

I used claude to help me understand some confusing concepts and to help me fix errors i kept getting in my code. I also used claude for the class hierarchy diagram.

## QUESTION 1: ENCAPSULATION

### HOW TO RUN:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### OUTPUT:

```
Deposit 8000: true
Deposit -50 (should fail): false
Withdraw with wrong PIN (should fail): false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null (should fail): false
Transfer to self (should fail): false
Kofi withdraws 1000 (more than balance, should fail): false
Withdraw 4500 (breaks daily limit, should fail): false
Change PIN with wrong old PIN (should fail): false
Change PIN to 12 (should fail): false
Change PIN to 5678: true
Old PIN after change (should fail): false
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (055****543): GHS 300.00
Ama transactions: 3
Kofi transactions: 1
```

### WHY THERE IS NO setBalance() AND NO getPin():

A setBalance() method would let any code put any amount in a wallet and skip the rules. The balance should only change through deposit, withdraw and transfer, because those check the amount, the PIN and the daily limit. A getPin() method would let other code read the PIN and use it to take money out. The class only needs to check whether a PIN is correct, so the PIN never has to leave it.

## QUESTION 2: INHERITANCE

### HOW TO RUN:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### OUTPUT:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

### CLASS HIERARCHY:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### OVERRIDING getRegistrationNumber() IN TAXI:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
The method is declared final in Vehicle, so no subclass is allowed to replace it. This means every vehicle returns its registration number the same way. I removed the override after testing.
```

## QUESTION 3: POLYMORPHISM

### HOW TO RUN:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### OUTPUT:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 2500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 20000.0
Kwame Addo is on a fixed amount
```

### COMPILE-TIME AND RUN-TIME POLYMORPHISM:

Compile-time polymorphism is the two calculateBonus methods in Payroll. They share a name but take different parameters, and the compiler picks one from the arguments.
Run-time polymorphism is the overriding of calculatePay() and getRole(). When toString() or totalPayroll() calls them, Java picks the version while the program is running.
Each employee prints the correct role although the array type is Employee[] because the array type only decides which methods I may call. The actual object decides which version runs.

## QUESTION 4: ABSTRACTION

### HOW TO RUN:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### OUTPUT:

```
SMS to 0241234567: Lab starts at 2pm. (GHS 0.05)
SMS to 0559876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
FAILED: invalid recipient 12345 for SMS
Email to student@st.ug.edu.gh: Your assignment marks have bee... (GHS 0.00)
Push to tok_abc12345: Lecture moved to JQB. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0559876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### TRYING new Notification(...)

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
Notification is abstract: it has methods with no body, so Java does not let me create it directly. I have to create one of its subclasses. I removed the line after testing.
```

### ABSTRACT CLASS AND INTERFACE:

Notification is an abstract class because all channels are kinds of notification and share fields, a constructor, getters and the same send() steps. Schedulable is an interface because it only describes an ability that some notifications have. SMS and email can be scheduled but push cannot, and a class can implement an interface while already extending another class.
